class Solution {
    public List<Integer> majorityElement(int[] nums) {

        List<Integer> result = new ArrayList<>();

        if(nums.length == 0)
            return result;
        
        //set 1st candisate
        int[] firstCand = new int[2];
        int[] secondCand = new int[2];

        for(int i = 0; i < nums.length; i++)
        {
            if(firstCand[1] == 0 || nums[i] == firstCand[0])
            {
                firstCand[0] = nums[i];
                firstCand[1] = ++firstCand[1];
            }
            else if(secondCand[1] == 0 || nums[i] == secondCand[0])
            {
                secondCand[0] = nums[i];
                ++secondCand[1];
            }
            else
            {
                //current element matches none, so we will reduce frequency of least frequent
                int minFreq = (firstCand[1] < secondCand[1] ? firstCand[0] : secondCand[0]);
               
                if(minFreq == firstCand[0])
                {
                    --firstCand[1];
                    if(firstCand[1] == 0)
                    {
                        firstCand[0] = nums[i];
                        firstCand[1] = 1;
                    }
                }
                else
                {
                    secondCand[1] = --secondCand[1];
                    if(secondCand[1] == 0)
                    {
                        secondCand[0] = nums[i];
                        secondCand[1] = 1;
                    }
                }
            }
        }

        System.out.println("firstCand : " + firstCand[0] + ": firstCandFreq = " + firstCand[1]);
        System.out.println("secondCand : " + secondCand[0] + ": secondCandFreq = " + secondCand[1]);
        
        firstCand[1] = 0;
        secondCand[1] = 0;

        for(int n : nums)
        {
            if(n == firstCand[0])
                ++firstCand[1];
        }

        for(int n : nums)
        {
            if(n == secondCand[0])
                ++secondCand[1];
        }


        if(firstCand[1] > nums.length/3)
            result.add(firstCand[0]);

        if(secondCand[1] > nums.length/3)
            result.add(secondCand[0]);
        

        System.out.println("firstCand : " + firstCand[0] + ": firstCandFreq = " + firstCand[1]);
        System.out.println("secondCand : " + secondCand[0] + ": secondCandFreq = " + secondCand[1]);
        
        return result;
    }
}