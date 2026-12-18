// Paul Tokhtuev | 4B

using UnityEngine;
using System.Collections.Generic;
using System.Collections;


// Currently does not work :(
// Got stuck on unity raycast logic only shooting rays forward and never back wards. 





// Anyone wanting to use this in unity in line pipe render needs a prefab cube that is put in the prefabCube refrence.

public class CubeManager : MonoBehaviour
{
    //private List<GameObject> cubes = new List<GameObject>();
    public GameObject prefabCube; // blueprint cube object
    public int startYLayer; // start amount of layers of each direction of layer
    public int startXLayer;
    public int startZLayer; 
   [SerializeField] private List<List<List<GameObject>>> cubes = new List<List<List<GameObject>>>();
   public List<Vector3> index = new List<Vector3>();
    void Start()
    {
        for(int x = 0; x < startXLayer; x++)
        { 
            List<List<GameObject>> listList = new List<List<GameObject>>(); // list of lists that needs to be filled with lists
            for(int y = 0; y < startYLayer; y++)
            {
                List<GameObject> list = new List<GameObject>(); // list of cubes that needs to be filled
                for(int z = 0; z < startZLayer; z++)
                {
                    
                    int random = Random.Range(0,2); // randomly adds cubes to the list, can change the range to inc/dec chances of cube being added
                    if(random == 1)
                    {
                        GameObject newCube = Instantiate(prefabCube, new Vector3(x,y,z), Quaternion.identity); // creates new cube
                        list.Add(newCube);
                         
                    }
                }
                listList.Add(list); // adds list of cubes to the list of lists
            }
            cubes.Add(listList);// adds list of lists of cubes to the list of lists of lists of cubes
          
        }
        // Discovered how to go through the 3d list. 
        //  for(int x = 0; x < cubes.Count; x++)
        // {
        //     for(int y = 0; y < cubes[x].Count; y++)
        //     {
        //         for(int z = 0; z < cubes[x][y].Count; z++)
        //         {
        //             Debug.Log(cubes[x][y][z].gameObject.transform.position + "index " + x +" "+ y +" "+ z);
        //         }
        //     }
        // }
        StartCoroutine(runCubes()); //Start the logic that runs for the code
    }

    // Update is called once per frame
    void Update()
    {
        
    }
    private void CheckSurroundingCubes()
    {
        
         for(int x = 0; x < cubes.Count; x++)
        {
            for(int y = 0; y < cubes[x].Count; y++)
            {
                for(int z = 0; z < cubes[x][y].Count; z++)
                {
                    int neihbors = rayCasting(cubes[x][y][z].gameObject.transform.position, new Vector3(x,y,z)); // Inputs every position of active cubes to raycast to see if they should live or not
                    if(neihbors < 2 || neihbors > 3) 
                    {
                       index.Add(new Vector3(x,y,z));
                    }
                }
            }
        }
    }

    private int rayCasting(Vector3 startPosition , Vector3 indexPos)
    {
        

         int aroundAmount =0;
        Vector3[] vectorMaxing = new Vector3[26] { // Every single possible position that could be a possible neighbor for the inputed Vector3 :)
        new Vector3(startPosition.x+1,startPosition.y,startPosition.z),
        new Vector3(startPosition.x+1,startPosition.y+1,startPosition.z),
        new Vector3(startPosition.x+1,startPosition.y-1,startPosition.z),
        new Vector3(startPosition.x+1,startPosition.y,startPosition.z+1),
        new Vector3(startPosition.x+1,startPosition.y,startPosition.z-1),
        new Vector3(startPosition.x+1,startPosition.y+1,startPosition.z+1),
        new Vector3(startPosition.x+1,startPosition.y+1,startPosition.z-1),
        new Vector3(startPosition.x+1,startPosition.y-1,startPosition.z+1),
        new Vector3(startPosition.x+1,startPosition.y-1,startPosition.z-1),
         new Vector3(startPosition.x-1,startPosition.y,startPosition.z),
        new Vector3(startPosition.x-1,startPosition.y+1,startPosition.z),
        new Vector3(startPosition.x-1,startPosition.y-1,startPosition.z),
        new Vector3(startPosition.x-1,startPosition.y,startPosition.z+1),
        new Vector3(startPosition.x-1,startPosition.y,startPosition.z-1),
        new Vector3(startPosition.x-1,startPosition.y+1,startPosition.z+1),
        new Vector3(startPosition.x-1,startPosition.y+1,startPosition.z-1),
        new Vector3(startPosition.x-1,startPosition.y-1,startPosition.z+1),
        new Vector3(startPosition.x-1,startPosition.y-1,startPosition.z-1),
        new Vector3(startPosition.x,startPosition.y+1,startPosition.z+1),
        new Vector3(startPosition.x,startPosition.y+1,startPosition.z-1),
        new Vector3(startPosition.x,startPosition.y+1,startPosition.z),
        new Vector3(startPosition.x,startPosition.y-1,startPosition.z+1),
        new Vector3(startPosition.x,startPosition.y-1,startPosition.z-1),
        new Vector3(startPosition.x,startPosition.y-1,startPosition.z),
        new Vector3(startPosition.x,startPosition.y,startPosition.z-1),
        new Vector3(startPosition.x,startPosition.y,startPosition.z+1)
        
        
        };


        for(int i =0; i < 26; i++)
        {
           RaycastHit hit;
            if(Physics.Raycast(startPosition,vectorMaxing[i], out hit, 1.5f)) // Raycast to check if there is a neighbor and increments the int to track how many neighbors there are
            {
                aroundAmount++;
                Debug.Log( "Vector maxing"+vectorMaxing[i] + " " +i + " " + startPosition + "Debug hit " + hit.transform.position); // big ahh debug
            }
        }
        Debug.Log(aroundAmount + " " +startPosition);
        
        return aroundAmount;
    }

    private void DestroySimultaneously ()
    {
       
        for (int i = 0; i < index.Count; i++)
        {
        Destroy(cubes[(int)index[i].x][(int)index[i].y][(int)index[i].z].gameObject);
        cubes[(int)index[i].x][(int)index[i].y].RemoveAt((int)index[i].z);
         
        }
        index.Clear();
    }

    private IEnumerator runCubes() // Runs logic for the code.
    {
        while(true)
        {
            CheckSurroundingCubes(); //Runs method and waits one second to run it again. 
           // DestroySimultaneously();
            yield return new WaitForSeconds(1.0f);
        }
        
    }
    
}
