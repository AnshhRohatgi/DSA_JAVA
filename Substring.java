// import java.util.*;

class abc {
    public int lengthOfLongestSubstring(String s) {
        java.util.Map<Character, Integer> lastSeen = new java.util.HashMap<>();
        int start = 0;
        int longest = 0;

        for (int end = 0; end < s.length(); end++) {
            char current = s.charAt(end);
            if (lastSeen.containsKey(current)) {
                start = Math.max(start, lastSeen.get(current) + 1);
            }
            lastSeen.put(current, end);
            longest = Math.max(longest, end - start + 1);
        }
        System.out.println(longest+" "+lastSeen);
        return longest;
    }
}

public class Substring {
    public static void main(String[] args) {
        abc a = new abc();
        a.lengthOfLongestSubstring("abcabcbb");
    }

}