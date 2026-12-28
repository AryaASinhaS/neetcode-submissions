class Solution {
    public int[] sortArray(int[] nums) {

        /*
        IP: Integer array
        OP: Sorted Integer array
        Edge Case: no element or single element -> return IP array
        Approach:
        - recursively divide the IP array to 2 halves
        - Keep dividing till the array length > 1
        - merge the resultant arrays in sorted way and return back to original call
        - the final merged array will be all sorted
        */

        if(nums.length <= 1)
            return nums;
        
        int ar1Len = (int)(nums.length/2);
        int ar2Len = (int)(nums.length - (nums.length/2));
        
        int[] ar1 = new int[ar1Len];
        int ar2[] = new int[ar2Len];

        for(int i = 0; i < ar1Len; i++)
            ar1[i] = nums[i];
        
        int j = 0;
        for(int i = ar1Len; i < nums.length; i++)
            ar2[j++] = nums[i];
        
        if(ar1.length > 1)
        {
            ar1 = sortArray(ar1);
        }

        if(ar2.length > 1)
        {
            ar2 = sortArray(ar2);
        }

        return mergeSortedArray(ar1, ar2);
    }

    //fn to merge 2 sorted arrays and return one  array
    public int[] mergeSortedArray(int[] ar1, int[] ar2)
    {
        if(ar1.length == 0)
            return ar2;
        
        if(ar2.length == 0)
            return ar1;
        
        int[] ar = new int[ar1.length + ar2.length];

        int i = 0, j = 0, k = 0;

        while(i < ar1.length && j < ar2.length)
        {
            ar[k++] = (ar1[i] <= ar2[j] ? ar1[i++] : ar2[j++]);
        }

        while(i < ar1.length)
        {
            ar[k++] = ar1[i++];
        }

        while(j < ar2.length)
        {
            ar[k++] = ar2[j++];
        }
        return ar;
    }
}