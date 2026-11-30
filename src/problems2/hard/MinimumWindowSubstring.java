package problems2.hard;

public class MinimumWindowSubstring {

    //https://leetcode.com/problems/minimum-window-substring/description/

    public String minWindow(String s, String t) {
        int start = 0;
        int end = 0;
        String result = s;
        boolean found = false;
        java.util.HashMap<Character, Integer> map = new java.util.HashMap();
        for (int i = 0; i< t.length(); i++){
            int occ = map.getOrDefault(t.charAt(i), 0);
            map.put(t.charAt(i), occ + 1);
        }

        while (end < s.length() && start < s.length()){
            Character c = s.charAt(end);
            if(map.containsKey(c)){
                map.put(c, map.get(c) - 1);
                //if(map.get(c) == 0) map.remove(c);

                while(map.values().stream().allMatch(val -> val <= 0) == true){
                    found = true;
                    String res = s.substring(start, end + 1);
                    if (res.length() < result.length()){
                        result = res;
                    }
                    Character l = s.charAt(start);
                    if(map.containsKey(l)){
                        map.put(l, map.get(l) + 1);
                    }
                    start++;
                }
                end++;
            }else{
                end ++;
            }
        }
        if(found) {
            return result;
        } else{
            return "";
        }

    }

}
