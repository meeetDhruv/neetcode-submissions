class Solution {
    public int maxArea(int[] height) {
        int i = 0;
        int j = height.length - 1;

        int maxArea = 0;

        while (i < j) {
      int width = j - i;

          int currentArea = width * Math.min(height[i], height[j]);
            maxArea = Math.max(maxArea, currentArea);

            if (height[i] < height[j]) {
                i++;
            } else {
                j--;
            }
        }

        return maxArea;
    }
}