class Solution {
    public boolean checkIfExist(int[] nums) {

        for(int i=0;i<nums.length;i++)
        {
            for(int j=0;j<i;j++)
            {
                if(nums[i]== 2*nums[j])
                {
                    return true;
                }
                else if( nums[j]== 2*nums[i])
                {
                    return true;
                }
            }
        }
        return false;
    }
}