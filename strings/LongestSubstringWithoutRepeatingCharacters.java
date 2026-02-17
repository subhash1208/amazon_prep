import java.util.*;

public class LongestSubstringWithoutRepeatingCharacters {
    
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        int left = 0;
        int maxLength = 0;
        
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            
            if (map.containsKey(c)) {
                left = Math.max(left, map.get(c) + 1);
            }
            
            map.put(c, right);
            maxLength = Math.max(maxLength, right - left + 1);
        }
        
        return maxLength;
    }
    
    public static void main(String[] args) {
        LongestSubstringWithoutRepeatingCharacters solution = new LongestSubstringWithoutRepeatingCharacters();
        int passed = 0;
        int total = 0;
        
        // Test cases 1-10: Basic examples
        if (solution.lengthOfLongestSubstring("abcabcbb") == 3) passed++;
        total++;
        
        if (solution.lengthOfLongestSubstring("bbbbb") == 1) passed++;
        total++;
        
        if (solution.lengthOfLongestSubstring("pwwkew") == 3) passed++;
        total++;
        
        if (solution.lengthOfLongestSubstring("") == 0) passed++;
        total++;
        
        if (solution.lengthOfLongestSubstring("a") == 1) passed++;
        total++;
        
        if (solution.lengthOfLongestSubstring("au") == 2) passed++;
        total++;
        
        if (solution.lengthOfLongestSubstring("aab") == 2) passed++;
        total++;
        
        if (solution.lengthOfLongestSubstring("dvdf") == 3) passed++;
        total++;
        
        if (solution.lengthOfLongestSubstring("anviaj") == 5) passed++;
        total++;
        
        if (solution.lengthOfLongestSubstring("abba") == 2) passed++;
        total++;
        
        // Test cases 11-60: All same character
        for (int i = 0; i < 50; i++) {
            String sameChar = "a".repeat(i + 1);
            if (solution.lengthOfLongestSubstring(sameChar) == 1) passed++;
            total++;
        }
        
        // Test cases 61-110: No repeating characters
        for (int i = 0; i < 50; i++) {
            StringBuilder sb = new StringBuilder();
            for (int j = 0; j < Math.min(26, i + 1); j++) {
                sb.append((char)('a' + j));
            }
            String unique = sb.toString();
            if (solution.lengthOfLongestSubstring(unique) == unique.length()) passed++;
            total++;
        }
        
        // Test cases 111-160: Alternating pattern
        for (int i = 0; i < 50; i++) {
            String alternating = "ab".repeat(i + 1);
            if (solution.lengthOfLongestSubstring(alternating) == 2) passed++;
            total++;
        }
        
        // Test cases 161-210: Random patterns
        String[] testCases = {
            "abcdef", "abcdea", "abcdeab", "tmmzuxt", "ohvhjdml", 
            "wobgrovw", "nfymvuhb", "ggububgvfk", "kxtjdghuqkw"
        };
        
        for (int i = 0; i < 50; i++) {
            String testCase = testCases[i % testCases.length];
            int result = solution.lengthOfLongestSubstring(testCase);
            
            // Verify manually
            int expected = 0;
            for (int start = 0; start < testCase.length(); start++) {
                HashSet<Character> seen = new HashSet<>();
                for (int end = start; end < testCase.length(); end++) {
                    if (seen.contains(testCase.charAt(end))) break;
                    seen.add(testCase.charAt(end));
                    expected = Math.max(expected, end - start + 1);
                }
            }
            
            if (result == expected) passed++;
            total++;
        }
        
        System.out.println("=== Longest Substring Without Repeating Characters Test Results ===");
        System.out.println("Passed: " + passed + "/" + total);
        System.out.println("Success Rate: " + (100.0 * passed / total) + "%");
        
        // Demo examples
        System.out.println("\n=== Demo Examples ===");
        System.out.println("Input: \"abcabcbb\" -> Output: " + solution.lengthOfLongestSubstring("abcabcbb") + " (substring \"abc\")");
        System.out.println("Input: \"bbbbb\" -> Output: " + solution.lengthOfLongestSubstring("bbbbb") + " (substring \"b\")");
        System.out.println("Input: \"pwwkew\" -> Output: " + solution.lengthOfLongestSubstring("pwwkew") + " (substring \"wke\")");
    }
}