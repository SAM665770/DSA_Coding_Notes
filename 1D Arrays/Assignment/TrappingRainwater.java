public class TrappingRainwater {
    public static void main(String args[]) {
        int height[] = { 0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1 };
        int height2[] = { 4, 2, 0, 3, 2, 5 };
        System.out.println(getTrappedRainWater(height2));
    }

    public static int getTrappedRainWater(int height[]) {
        int n = height.length;

        // calculating left max boundary of all elements - array
        int leftMax[] = new int[n];
        leftMax[0] = height[0];
        for(int i=1;i<n;i++){
            leftMax[i] = Math.max(height[i],leftMax[i-1]);
        }

        //calculating right max boundary of all elements - array
        int rightMax[] = new int[n];
        rightMax[n-1] = height[n-1];
        for(int i=n-2;i>=0;i--){
            rightMax[i] = Math.max(height[i],rightMax[i+1]);
        }

        //loop for calculating trapped rainwater
        int trappedWater = 0;
        for(int i=0;i<n;i++){
            int waterLevel = Math.min(leftMax[i],rightMax[i]);
            trappedWater += waterLevel-height[i];
        }
        return trappedWater;

    }
}
