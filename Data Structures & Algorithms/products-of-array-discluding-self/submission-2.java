class Solution {
    public int[] productExceptSelf(int[] nums) {

        int len = nums.length;

        int[] preproduct = new int[len];
        int[] postproduct = new int[len];
        int[] result = new int[len];

        preproduct[0] = 1;
        postproduct[len-1] = 1;

        for(int i = 1; i < len; i++)
        {
            preproduct[i] = preproduct[i-1] * nums[i-1];
        }

        for(int i = len-2; i >= 0; i--)
        {
            postproduct[i] = postproduct[i+1] * nums[i+1];
        }

        for(int i = 0; i < len; i++)
        {
            result[i] = preproduct[i] * postproduct[i];
        }
        
        return result;
    }
}  
