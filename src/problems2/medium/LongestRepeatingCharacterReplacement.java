package problems2.medium;

public class LongestRepeatingCharacterReplacement {

    //https://leetcode.com/problems/longest-repeating-character-replacement/


    public int characterReplacement(String s, int k) {
        int left = 0;
        int right = 0;
        int maxLen = 0;
        java.util.HashMap<Character, Integer> map = new java.util.HashMap<>();

        while (left<= right && right <= s.length()-1){
            char cur = s.charAt(right);
            if(map.containsKey(cur)){
                map.put(cur, map.get(cur) + 1);
            }else{
                map.put(cur, 1);
            }
            int maxVal = java.util.Collections.max(map.values());
            int curLen = right - left + 1;
            //exceeded allowed number of replacements
            if(curLen > (maxVal + k)){
                char l = s.charAt(left);
                if(map.get(l) == 1){
                    map.remove(l);
                }else{
                    map.put(l, map.get(l)-1);
                }
                left++;
                right++;
            }else{
                maxLen = Math.max(maxLen, curLen);
                right++;
            }
        }

        return maxLen;
    }

}
