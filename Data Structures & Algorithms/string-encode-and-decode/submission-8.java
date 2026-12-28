class Solution {

    public String encode(List<String> strs) {
        StringBuilder result = new StringBuilder();
        for(int i = 0; i < strs.size(); i++)
        {
            result.append("#.#").append(strs.get(i).length()).append("#.#").append(strs.get(i));
        }
        return result.toString();
    }

    public List<String> decode(String str) {
        List<String> result = new ArrayList<>();

        int startPos = 3, endPos = 0;

        while(startPos < str.length())
        {
            endPos = str.indexOf("#.#", startPos);
            int len = Integer.parseInt(str.substring(startPos, endPos));
            String currStr = str.substring(endPos+3, endPos+3+len);
            result.add(currStr);
            startPos = endPos+3+len+3;
        }

        return result;
    }
}
