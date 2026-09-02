public class trappedwater {
    // time complexity for these is propertional to the height or the numbers in the
    // height array hence it is O(n)
    public static int waterlevel(int height[]) {
        // calculate left max and
        int[] leftMax = new int[height.length];
        leftMax[0] = height[0];
        for (int i = 1; i < height.length; i++) {
            leftMax[i] = Math.max(leftMax[i - 1], height[i]);
        }

        // calculate right max boundary
        int[] rightMax = new int[height.length];
        rightMax[height.length - 1] = height[height.length - 1];
        for (int i = height.length - 2; i >= 0; i--) {
            rightMax[i] = Math.max(rightMax[i + 1], height[i]);
        }

        // run a loop for to calculate waterlevel at each index
        int trapwater = 0;
        for (int i = 0; i < height.length; i++) {
            int waterlevel = Math.min(leftMax[i], rightMax[i]);
            trapwater += waterlevel - height[i];

        }

        return trapwater;
        // sum all the water level
    }

    public static void main(String args[]) {
        int height[] = { 4, 2, 0, 6, 2, 3, 5 };

        System.out.println(waterlevel(height));
    }
}
