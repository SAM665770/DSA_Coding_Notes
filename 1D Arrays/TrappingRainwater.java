public class TrappingRainwater {
    public static void main(String args[]) {
        int height[] = { 4, 2, 0, 6, 3, 2, 5 };
        // System.out.println(trappingRainwater(height));
        System.out.println(trap(height));
    }

    // Time Complexity => O(n)
    // Space Complexity => O(n)
    public static int trappingRainwater(int[] height) {
        int n = height.length;

        // calculate left max boundary - matrixay
        int leftMax[] = new int[n];
        leftMax[0] = height[0];
        for (int i = 1; i < n; i++) {
            leftMax[i] = Math.max(height[i], leftMax[i - 1]);
        }

        // calculate the right max boundary - matrixay
        int rightMax[] = new int[n];
        rightMax[n - 1] = height[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            rightMax[i] = Math.max(height[i], rightMax[i + 1]);
        }

        // loop for calculating trapped water
        int trappedWater = 0;
        for (int i = 1; i < n - 1; i++) {
            // waterLevel = min(leftmax boundary, rightmax boundary)
            int waterLevel = Math.min(leftMax[i], rightMax[i]);

            // trapped water = waterlevel - height[i]
            trappedWater += waterLevel - height[i];
        }

        return trappedWater;
    }

    // Most Optimized Soln
    // Time Complexity => O(n)
    // Space Complexity => O(1)
    public static int trap(int[] height) {
        int n = height.length;

        int s = 0;
        int e = n - 1;
        int ans = 0;

        int lmax = height[s];
        int rmax = height[e];

        while (s < e) {
            rmax = Math.max(rmax, height[e]);
            lmax = Math.max(lmax, height[s]);

            if (lmax < rmax) {
                ans += lmax - height[s];
                s++;
            } else {
                ans += rmax - height[e];
                e--;
            }
        }
        return ans;
    }
}
