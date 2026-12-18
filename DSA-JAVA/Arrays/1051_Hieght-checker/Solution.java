class Solution {
    public int heightChecker(int[] height) {
        int[] res = new int[height.length];

        for(int i = 0; i < height.length; i++) {
            res[i] = height[i];
        }

        Arrays.sort(res);

        int count = 0;

        for(int i = 0; i < res.length; i++) {
            if(res[i] != height[i]) {
                count++;
            }
        }

        return count;
    }
}
