class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        /*
        IP: Array of string
        OP: List of List of Strings
        Edge Case: Empty array, return empty list of List
        Approcah:
        - find freqArray of each string
        - Convert frequencyArray to a string with each freq concatenated with a delimiter
        - Create a hashmap to strore String of freqArray as key and list of strings with same freqArray as value
        - return all the lists as result
        */

        List<List <String>> result = new ArrayList<>();

        if(strs.length == 0)
            return result;
        
        HashMap<String, List<String>> groups = new HashMap<>();

        //iterate over input array
        for(int i = 0; i < strs.length; i++)
        {
            String curr = strs[i];

            //convert curr to freqArray
            String freqArrayCurr = convertToFreqArray(curr);
            List<String> currList = new ArrayList<>();

            if(groups.containsKey(freqArrayCurr))
            {
                currList = groups.get(freqArrayCurr);
            }
            currList.add(curr);
            groups.put(freqArrayCurr, currList);
        }

        //accumulate all lists
        groups.forEach((key, value) ->
        {
            result.add(value);
        });
        return result;
    }

    //fn. to find freqArray
    public static String convertToFreqArray(String curr)
    {
        String result = "", str = curr.toLowerCase();

        int[] freqArray = new int[26];

        for(int i = 0; i < str.length(); i++)
        {
            char c = str.charAt(i);
            freqArray[c - 'a'] = freqArray[c - 'a'] + 1;
        }

        for(int i = 0; i < freqArray.length; i++)
        {
            result = result + "" + freqArray[i] + ".";
        }
        return result;
    }
}
