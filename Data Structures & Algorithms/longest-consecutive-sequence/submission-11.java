class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> allNums = new HashSet<>();
        for (int num : nums) {
            allNums.add(num);
        }
        HashSet<Integer> visited = new HashSet<>();
        int result = 0;

        for(int i = 0; i < nums.length; i++)
        {
            if(visited.contains(nums[i]))
                continue;
            else
            {
                int counter = 1;
                int currentVal = nums[i]+1;
                visited.add(nums[i]);
                while(allNums.contains(currentVal))
                {
                    counter = counter + 1;
                    visited.add(currentVal);
                    currentVal = currentVal+1;
                }

                currentVal = nums[i]-1;
                while(allNums.contains(currentVal))
                {
                    counter = counter + 1;
                    visited.add(currentVal);
                    currentVal = currentVal-1;
                }

                result = Math.max(result, counter);
            }
        }
        return result;
    }
}
