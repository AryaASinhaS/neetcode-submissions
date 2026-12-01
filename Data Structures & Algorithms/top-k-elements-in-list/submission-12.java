class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        /* IP: integer array, integer k
        OP: array of k elements
        Edge Case: Integer array emplty, return empty array; k = 0, return empty array
        Approach: Create a hashmap to store frequency of all elements
        Create an array of n length and get top k elements from end
        */

        int[] result = new int[k];

        //edge cases
        if(nums.length == 0 || k == 0)
            return result;
        
        HashMap<Integer, Integer> freqMap = new HashMap<>();

        for(int n : nums)
        {
            int count = 0;

            if(freqMap.containsKey(n))
                count = freqMap.get(n);
            
            freqMap.put(n, ++count);
        }

        ArrayList<ArrayList<Integer>> freqArray = new ArrayList<>();

        for(int i = 0; i < nums.length; i++)
        {
            freqArray.add(new ArrayList<>());
        }

        for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
            int key = entry.getKey();
            int value = entry.getValue();

            //System.out.println(" key = " + key + " value = " + value);
            
            freqArray.get(--value).add(key);
            //System.out.println(" freqArray[f] = " + key + " value = " + value);
        }

        int count = 0;
        for(int f = freqArray.size()-1; f >= 0; f--)
        {
            if(count == k)
                break;
            
            //System.out.println(" freqArray[f] = " + freqArray[f]);
            if(freqArray.get(f) != null)
            {
                for(int val : freqArray.get(f))
                    result[count++] = val;
            }
        }

        return result;
    }
}
