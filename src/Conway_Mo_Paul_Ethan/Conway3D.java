//Ethan Tang 4B

import java.util.*;

public class Conway3D {

    public static Scanner input = new Scanner(System.in);
    public static TreeSet<int[]> activeX = new TreeSet<>((a,b)->{
        int c = Integer.compare(a[0],b[0]);
        if (c != 0) return c;
        return Arrays.compare(a, b);
    });
    public static HashMap<int[],int[]> prevVote = new HashMap<>();
    public static ArrayList<int[]> nextActive = new ArrayList<>();
    public static ArrayList<int[]> activatingCubes = new ArrayList<>();
    public static ArrayList<int[]>blackList=new ArrayList<>();

    public static void main (String[] args){
        // load in initial active coordinates 
        int[][] config ={
            {0, 0, 0}, {0, 1, 0}, {1, 0, 0}, {1, 1, 0}
        };

        for(int [] c : config){
            activeX.add(c);
            activeX.add(c);
            activeX.add(c);
        }

        System.out.println(Arrays.deepToString(activeX.toArray()));

        int remainActive;
        while(true){
            blackList.clear();
            for(int[]coord : activeX){
                remainActive=0;
                activatingCubes.clear();
                activatingCubes.add(coord);
                for(int[]next : activeX.subSet(coord, false,new int[]{coord[0]+2,Integer.MAX_VALUE,Integer.MAX_VALUE},true)){
                    if(Math.abs(next[1]-coord[1])<3 && Math.abs(next[2]-coord[2])<3 && Math.abs(next[0]-coord[0])<3){
                        activatingCubes.add(next);
                    }if(Math.abs(next[1]-coord[1])<2 && Math.abs(next[2]-coord[2])<2 && Math.abs(next[0]-coord[0])<2){
                        remainActive=remainActive+1;
                    }
                }

                if(activatingCubes.size()==3){
    
                    for(int i2= Math.max(activatingCubes.get(0)[0],Math.max(activatingCubes.get(1)[0],activatingCubes.get(2)[0]))-1 ; i2<=Math.min(activatingCubes.get(0)[0],Math.min(activatingCubes.get(1)[0],activatingCubes.get(2)[0]))+1;i2++){
                        for(int i3= Math.max(activatingCubes.get(0)[1],Math.max(activatingCubes.get(1)[1],activatingCubes.get(2)[1]))-1 ; i3<=Math.min(activatingCubes.get(0)[1],Math.min(activatingCubes.get(1)[1],activatingCubes.get(2)[1]))+1;i3++){
                            for(int i4= Math.max(activatingCubes.get(0)[2],Math.max(activatingCubes.get(1)[2],activatingCubes.get(2)[2]))-1 ; i4<=Math.min(activatingCubes.get(0)[2],Math.min(activatingCubes.get(1)[2],activatingCubes.get(2)[2]))+1; i4++){
                                nextActive.add(new int[]{i2,i3,i4});
                            }
                        }
                    }

                }else if(activatingCubes.size()>3){
                    findCross();
                }

                if(remainActive==2 || remainActive == 3){
                    nextActive.add(coord);
                    blackList.removeIf(arr->Arrays.equals(arr,coord));
                }
            }
            activeX.clear();

            for (int i=0;i<nextActive.size();i++){
                activeX.add(nextActive.get(i));
            }
            for(int i=0;i<blackList.size();i++){
                activeX.remove(blackList.get(i));
            }
            System.out.println(Arrays.deepToString(activeX.toArray()));

            if(!input.nextLine().equals("")){
                break;
            }
        }
    }

    public static void findCross(){
        for(int i=max(0)-1;i<=min(0)+1;i++){
            for(int i2=max(1)-1;i2<=min(1)+1;i2++){
                for(int i3=max(2)-1;i3<=min(2)+1;i3++){
                    blackList.add(new int[]{i,i2,i3});
                }
            }
        }
    }
    public static int min(int dim){
        int fMin=Math.min(activatingCubes.get(0)[dim],activatingCubes.get(1)[dim]);
        for(int i=2;i<activatingCubes.size();i++){
            fMin=Math.min(fMin,activatingCubes.get(i)[dim]);
        }
        return fMin;  
    }
    public static int max(int dim){
        int fMax=Math.max(activatingCubes.get(0)[dim],activatingCubes.get(1)[dim]);
        for(int i=2;i<activatingCubes.size();i++){
            fMax=Math.max(fMax,activatingCubes.get(i)[dim]);
        }   
        return fMax;
    }
}
