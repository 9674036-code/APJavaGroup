import java.util.*;

public class Conway3D {

    public static TreeSet<int[]> activeX = new TreeSet<>((a,b)->{
        int c = Integer.compare(a[0],b[0]);
        if (c != 0) return c;
        return Arrays.compare(a, b);
    });
    public static TreeSet<int[]> activeY = new TreeSet<>((a,b)->{
        int c = Integer.compare(a[1],b[1]);
        if (c != 0) return c;
        return Arrays.compare(a, b);
    });
    public static TreeSet<int[]> activeZ = new TreeSet<>((a,b)->{
        int c = Integer.compare(a[2],b[2]);
        if (c != 0) return c;
        return Arrays.compare(a, b);
    });

    public static ArrayList<TreeSet<int[]>> active = new ArrayList<>();
    public static ArrayList<int[]> nextActive = new ArrayList<>();

    public static void main (String[] args){

        // load in initial active coordinates 
        activeX.add(new int[]{1,1,1});
        activeX.add(new int[]{2,1,1});
        activeX.add(new int[]{1,2,1});

        activeY.add(new int[]{1,1,1});
        activeY.add(new int[]{2,1,1});
        activeY.add(new int[]{1,2,1});

        activeZ.add(new int[]{1,1,1});
        activeZ.add(new int[]{2,1,1});
        activeZ.add(new int[]{1,2,1});

        active.add(activeX);
        active.add(activeY);
        active.add(activeZ);

        System.out.println(Arrays.deepToString(activeX.toArray()));

        int remainActive;
        int activate;
        ArrayList<int[]> activatingCubes = new ArrayList<>();
        for(int i=0;i<3;i++){
            for(int[]coord : active.get(i)){
                remainActive=0;
                activate=0;
                activatingCubes.clear();
                activatingCubes.add(coord);
                for(int[]next : active.get(i).subSet(coord, new int[]{coord[0]+2,Integer.MAX_VALUE,Integer.MAX_VALUE})){
                    if(Math.abs(next[1]-coord[1])<2 && Math.abs(next[2]-coord[2])<2 && Math.abs(next[0]-coord[0])<2){
                        remainActive=remainActive+1;
                    }else if(Math.abs(next[1]-coord[1])<3 && Math.abs(next[2]-coord[2])<3 && Math.abs(next[0]-coord[0])<3){
                        activate=activate+1;
                        activatingCubes.add(next);
                    }
                }
                if(remainActive==2 || remainActive == 3){
                    nextActive.add(coord);
                }
                if(activate==3){
    
                    for(int i2= Math.max(activatingCubes.get(0)[0],Math.max(activatingCubes.get(1)[0],activatingCubes.get(2)[0]))-1 ; i2<Math.min(activatingCubes.get(0)[0],Math.min(activatingCubes.get(1)[0],activatingCubes.get(2)[0]));i2++){
                        for(int i3= Math.max(activatingCubes.get(0)[1],Math.max(activatingCubes.get(1)[1],activatingCubes.get(2)[1]))-1 ; i3<Math.min(activatingCubes.get(0)[1],Math.min(activatingCubes.get(1)[1],activatingCubes.get(2)[1]));i3++){
                            for(int i4= Math.max(activatingCubes.get(0)[2],Math.max(activatingCubes.get(1)[2],activatingCubes.get(2)[2]))-1 ; i4<Math.min(activatingCubes.get(0)[2],Math.min(activatingCubes.get(1)[2],activatingCubes.get(2)[2])); i4++){
                                nextActive.add(new int[]{i2,i3,i4});
                            }
                        }
                    }
                    nextActive.add(new int[]{});

                }
            }
        }
    }

}
