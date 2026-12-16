class Solution {
    public boolean validMountainArray(int[] arr) {
        int i= 0;
        int j= arr.length-1;

        if ( arr.length<3) return false;

       while(i<j)
       {
            if (arr[i]<arr[i+1])
            {
                i++;
            }
            else if(arr[j]<arr[j-1])
            {
                j--;
            }
            else break;
       }
       if (i!=0 && j!=arr.length-1 && i==j)
       {
        return true;
       }
       else return false;
    } 
}