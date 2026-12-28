class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        if(k == 0 || nums.length <= 1)
            return nums;
        
        //create a hashmap and store all numbers with their respective frequency
        HashMap<Integer, Integer> freqCount = new HashMap<>();

        for(int n : nums)
        {
            int count = 0;
            if(freqCount.containsKey(n))
            {
                count = freqCount.get(n);
            }
            freqCount.put(n, count+1);
        }

        //create an array to store list of numbers as per their freq
        List<Integer>[] freqAr = new List[nums.length+1];

        //traverse the hashmap and fill the array
        freqCount.forEach((key, value) ->
        {
            List<Integer> numList = new ArrayList<>();
            if(freqAr[value] != null)
            {
                numList = freqAr[value];
            }
            numList.add(key);
            freqAr[value] = numList;
        });

        //fetch k elements from this array
        int counter = 0;
        int[] result = new int[k];

        for(int i = nums.length; counter < k && i > 0; i--)
        {
            if(freqAr[i] == null)
                continue;
            if(freqAr[i].size() > 1)
            {
                for(int j = 0; counter < k && j < freqAr[i].size(); j++)
                {
                    result[counter++] = freqAr[i].get(j);
                }
            }
            else if(freqAr[i].size() == 1)
            {
                result[counter++] = freqAr[i].get(0);
            }
            else
                continue;
        }
        return result;
    }
}
