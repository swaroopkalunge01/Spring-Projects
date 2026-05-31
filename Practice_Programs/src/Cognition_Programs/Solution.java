package Cognition_Programs;
import java.util.HashSet;

public class Solution {
    public int lengthOfLongestSubstring(String s) {
        // Set to store characters in the current window
        HashSet<Character> set = new HashSet<>();

        int left = 0, right = 0;
        int maxLength = 0;

        // Iterate over the string with right pointer
        while (right < s.length()) {
            char currentChar = s.charAt(right);

            // If character is already in the set, shrink window from left
            while (set.contains(currentChar)) {
                set.remove(s.charAt(left));
                left++;
            }

            // Add current character and update maxLength
            //set.add(currentChar);
            maxLength = Math.max(maxLength, right - left + 1);

            right++;
        }
        return maxLength;
    }
    public static void main(String[] args) {
    	Solution obj = new Solution();
    	String str = "abcabcbb";
    	int result = obj.lengthOfLongestSubstring(str);
    	System.out.println("Longest substring length : " +result);
    }
}