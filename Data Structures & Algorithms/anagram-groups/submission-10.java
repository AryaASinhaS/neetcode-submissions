class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        /**
        IP: Array of strings
        OP: List of List of strings with words of same anagram grouped together
        Edge Case: Empty IP Array
        Approach: Convert each word to a frequency array, group words with similar frequency array as one list
        **/

        HashMap<String, List<String>> hm = new HashMap<>();

        for(int i = 0; i < strs.length; i++)
        {
            //convert each word to freqAr
            String freqArWord = frequencyArrayConversion(strs[i]);
            List<String> currList = new ArrayList<>();


            if(hm.containsKey(freqArWord))
            {
                currList = hm.get(freqArWord);
            }
            currList.add(strs[i]);
            hm.put(freqArWord, currList);
        }
        List<List<String>> result = new ArrayList<>();

        // Directly converts all map values into a List<List<String>>
        for (List<String> group : hm.values()) {
            result.add(group);
        }
        return result;
    }

    public String frequencyArrayConversion(String s)
    {
        int[] freqAr = new int[26];
        for(int i = 0; i < s.length(); i++)
        {
            char c = s.charAt(i);
            freqAr[c - 'a'] = freqAr[c - 'a'] + 1;
        }

        //convert freqAr to a string
        String freqArWord = "";
        for(int i = 0; i < freqAr.length; i++)
        {
            freqArWord = freqArWord + freqAr[i] + ".";
        }
        return freqArWord;
    }
}
