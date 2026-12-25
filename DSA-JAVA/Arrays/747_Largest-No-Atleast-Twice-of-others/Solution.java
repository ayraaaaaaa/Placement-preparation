class Solution {
    public int dominantIndex(int[] nums) {
        int max= 0;
        int i;
        for(i=0; i<nums.length; i++)
        {
            if(nums[i]>nums[max])
            {
                max=i;
            }
        }
        int j=0;
        while(j<nums.length)
        {
            if(nums[max]<2*nums[j] && j!=max)
            {
                return -1;
            }
            j++;
        } 
        return max;
    }
}