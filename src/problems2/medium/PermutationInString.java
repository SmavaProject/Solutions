package problems2.medium;

public class PermutationInString {

    //https://leetcode.com/problems/permutation-in-string/

    public boolean checkInclusion(String s1, String s2) {
        java.util.HashMap<Character, Integer> map = s1(s1);

        int start = 0;
        int end = 0;
        while (end < s2.length()){
            Character curr = s2.charAt(end);
            if(map.containsKey(curr)){
                int num = map.get(curr);
                if(num == 1){
                    map.remove(curr);
                }else{
                    map.put(curr, map.get(curr) -1);
                }
                //we found all chars
                if(map.size() == 0) {
                    return true;
                }
                end++;
            }else{
                //a righ char is not a part of the permutation,
                //move the window one char left
                Character left = s2.charAt(start);
                map.put(left, map.getOrDefault(left, 0) + 1);
                start++;
            }
        }

        return false;
    }

    public java.util.HashMap<Character, Integer> s1 (String s1){
        java.util.HashMap<Character, Integer> map = new java.util.HashMap<>();
        for (char c: s1.toCharArray()){
            Integer count = map.getOrDefault(c, 0);
            map.put(c, count + 1);
        }

        return map;
    }

}
