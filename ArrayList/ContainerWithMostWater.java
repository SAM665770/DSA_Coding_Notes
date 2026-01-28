package ArrayList;

import java.util.ArrayList;

public class ContainerWithMostWater {
    public static void main(String args[]){
        ArrayList<Integer> height = new ArrayList<>();
        height.add(1);
        height.add(8);
        height.add(6);
        height.add(2);
        height.add(5);
        height.add(4);
        height.add(8);
        height.add(3);
        height.add(7);
        System.out.println(maxWater(height));
        System.out.println(storeWater(height));
    }


    // Brute Force
    // Time Complexity => O(n2), Space Complexity
    public static int maxWater(ArrayList<Integer> height){
        int maxWater = 0;
        for(int i=0;i<height.size();i++){
            for(int j=i+1;j<height.size();j++){
                int ht = Math.min(height.get(i),height.get(j));
                int wt = j-i;
                int currWater = ht*wt;
                maxWater = Math.max(currWater,maxWater);
            }
        }
        return maxWater;
    }

    // Two-Pointer Approach
    // Time Complexity => O(n)
    public static int storeWater(ArrayList<Integer> height){
        int s=0;
        int e=height.size()-1;
        int maxWater=0;
        while(s<e){
            // maxWater = Math.max(maxWater,Math.min(height.get(s),height.get(e))*(e-s));

            //calculate water area
            int ht = Math.min(height.get(s),height.get(e));
            int wt = e-s;
            int currWater = ht*wt;
            maxWater = Math.max(currWater,maxWater);

            //update pointer
            if(height.get(s)<height.get(e))
            s++;
            else
            e--;
        }
        return maxWater;
    }
}
