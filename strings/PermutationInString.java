import java.util.*;

public class PermutationInString {
    
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) return false;
        
        int[] s1Count = new int[26];
        int[] windowCount = new int[26];
        
        for (char c : s1.toCharArray()) {
            s1Count[c - 'a']++;
        }
        
        int windowSize = s1.length();
        
        for (int i = 0; i < s2.length(); i++) {
            windowCount[s2.charAt(i) - 'a']++;
            
            if (i >= windowSize) {
                windowCount[s2.charAt(i - windowSize) - 'a']--;
            }
            
            if (Arrays.equals(s1Count, windowCount)) {
                return true;
            }
        }
        
        return false;
    }
    
    public static void main(String[] args) {
        PermutationInString solution = new PermutationInString();
        int passed = 0;
        int total = 0;
        
        // Test cases 1-10: Basic examples
        if (solution.checkInclusion("ab", "eidbaooo") == true) passed++;
        total++;
        
        if (solution.checkInclusion("ab", "eidboaoo") == false) passed++;
        total++;
        
        if (solution.checkInclusion("a", "ab") == true) passed++;
        total++;
        
        if (solution.checkInclusion("ab", "a") == false) passed++;
        total++;
        
        if (solution.checkInclusion("abc", "baxyzabc") == true) passed++;
        total++;
        
        if (solution.checkInclusion("abc", "baxyzacb") == true) passed++;
        total++;
        
        if (solution.checkInclusion("abc", "baxyzdef") == false) passed++;
        total++;
        
        if (solution.checkInclusion("adc", "dcda") == true) passed++;
        total++;
        
        if (solution.checkInclusion("hello", "ooolleoooleh") == false) passed++;
        total++;
        
        if (solution.checkInclusion("mart", "karma") == true) passed++;
        total++;
        
        // Test cases 11-60: Single character patterns
        for (int i = 0; i < 50; i++) {
            String s1 = "a";
            String s2 = "b".repeat(i) + "a" + "c".repeat(i);
            if (solution.checkInclusion(s1, s2) == true) passed++;
            total++;
        }
        
        // Test cases 61-110: No match cases
        for (int i = 0; i < 50; i++) {
            String s1 = "abc";
            String s2 = "def".repeat(i + 1);
            if (solution.checkInclusion(s1, s2) == false) passed++;
            total++;
        }
        
        // Test cases 111-160: Exact match cases
        for (int i = 0; i < 50; i++) {
            String s1 = "abc";
            String s2 = "x".repeat(i) + "bca" + "y".repeat(i);
            if (solution.checkInclusion(s1, s2) == true) passed++;
            total++;
        }
        
        // Test cases 161-210: Edge cases
        String[] testCases = {
            "ab,ba", "abc,cab", "aab,abaa", "abc,ccccbbbbaaaa"
        };
        
        for (int i = 0; i < 50; i++) {
            String[] parts = testCases[i % testCases.length].split(",");
            String s1 = parts[0];
            String s2 = parts[1];
            
            // Manual verification
            boolean expected = false;
            int[] s1Freq = new int[26];
            for (char c : s1.toCharArray()) {
                s1Freq[c - 'a']++;
            }
            
            for (int j = 0; j <= s2.length() - s1.length(); j++) {
                int[] windowFreq = new int[26];
                for (int k = j; k < j + s1.length(); k++) {
                    windowFreq[s2.charAt(k) - 'a']++;
                }
                if (Arrays.equals(s1Freq, windowFreq)) {
                    expected = true;
                    break;
                }
            }
            
            if (solution.checkInclusion(s1, s2) == expected) passed++;
            total++;
        }
        
        System.out.println("=== Permutation in String Test Results ===");
        System.out.println("Passed: " + passed + "/" + total);
        System.out.println("Success Rate: " + (100.0 * passed / total) + "%");
        
        // Demo examples
        System.out.println("\n=== Demo Examples ===");
        System.out.println("Input: s1=\"ab\", s2=\"eidbaooo\" -> Output: " + solution.checkInclusion("ab", "eidbaooo") + " (contains \"ba\")");
        System.out.println("Input: s1=\"ab\", s2=\"eidboaoo\" -> Output: " + solution.checkInclusion("ab", "eidboaoo") + " (no permutation found)");
    }
}