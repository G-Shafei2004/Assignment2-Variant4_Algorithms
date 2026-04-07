import java.util.HashSet;

/*
Task 5: Longest Substring Without Repeating Characters

Idea:
Use sliding window with two pointers (left and right).
Use a HashSet to store characters in current window.
If duplicate appears, remove from left until valid.

Time Complexity: O(n)
Space Complexity: O(n)
*/

public class Task5LongestSubstring {

    public static int lengthOfLongestSubstring(String s) {
        HashSet<Character> set = new HashSet<>();
        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < s.length(); right++) {
            while (set.contains(s.charAt(right))) {
                set.remove(s.charAt(left));
                left++;
            }

            set.add(s.charAt(right));
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }

    public static void main(String[] args) {
        String s = "abcabcbb";

        int result = lengthOfLongestSubstring(s);

        System.out.println("Input: " + s);
        System.out.println("Longest substring length: " + result);
    }
}