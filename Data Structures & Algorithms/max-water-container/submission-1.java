class Solution {
    public int maxArea(int[] height) {
        int maxWater = 0;

        for (int i = 0; i < height.length; i++) {
            for (int j = i + 1; j < height.length; j++) {
                int width = j - i;
                int Area = width * Math.min(height[i], height[j]);
                // maxWater = Math.max(maxWater, Area);
            }
        }

        return maxWater;
    }
}
