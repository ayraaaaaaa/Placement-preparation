class Solution {
    public void duplicateZeros(int[] arr) {
        int zeroes=0;
        for(int i=0; i<arr.length; i++)
        {
            if(arr[i]==0)
            {
                zeroes= zeroes+1;
            }
        }

        int i= arr.length-1;
        int j=arr.length + zeroes -1;

        while(i>=0)
        {
            if(j<arr.length)
            {
                arr[j]=arr[i];
            }

            if(arr[i]==0)
            {
                j--;

                if(j<arr.length)
                {
                    arr[j]=0;
                }
            }

            i--;
            j--;
        }
    }
}