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

        System.out.println(Arrays.deepToString(activeX.toArray()));

        int remainActive;
        int activate;
        for(int[]coord:activeX){
            remainActive=0;
            activate=0;
            for(int[]next : activeX.subSet(coord, new int[]{coord[0]+2,Integer.MAX_VALUE,Integer.MAX_VALUE})){
                if(Math.abs(next[1]-coord[1])<2&&Math.abs(next[2]-coord[2])<2&&Math.abs(next[0]-coord[0])<2){
                    remainActive=remainActive+1;
                }
            }
        }
    }    
}
