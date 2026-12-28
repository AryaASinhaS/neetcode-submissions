class Solution {
    public void sortColors(int[] nums) {

        if(nums.length <= 1)
            return;
        
        int zeroCntr = 0, oneCntr = 0, twoCntr = 0;

        for(int n : nums)
        {
            switch(n)
            {
                case 0  : ++zeroCntr; break;
                case 1  : ++oneCntr; break;
                case 2  : ++twoCntr; break;
            }
        }

        int i = 0;
        
        while(zeroCntr-- > 0)
                nums[i++] = 0;
        
        while(oneCntr-- > 0)
                nums[i++] = 1;
        
        while(twoCntr-- > 0)
                nums[i++] = 2;
    }
}