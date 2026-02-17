public class ValidAnagram {
    
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;
        
        int[] count = new int[26];
        
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;
        }
        
        for (int c : count) {
            if (c != 0) return false;
        }
        
        return true;
    }
    
    public static void main(String[] args) {
        ValidAnagram solution = new ValidAnagram();
        int passed = 0;
        int total = 0;
        
        // Test cases 1-10: Basic examples
        if (solution.isAnagram("anagram", "nagaram") == true) passed++;
        total++;
        
        if (solution.isAnagram("rat", "car") == false) passed++;
        total++;
        
        if (solution.isAnagram("a", "a") == true) passed++;
        total++;
        
        if (solution.isAnagram("ab", "ba") == true) passed++;
        total++;
        
        if (solution.isAnagram("abc", "bca") == true) passed++;
        total++;
        
        if (solution.isAnagram("abc", "def") == false) passed++;
        total++;
        
        if (solution.isAnagram("", "") == true) passed++;
        total++;
        
        if (solution.isAnagram("a", "ab") == false) passed++;
        total++;
        
        if (solution.isAnagram("listen", "silent") == true) passed++;
        total++;
        
        if (solution.isAnagram("evil", "vile") == true) passed++;
        total++;
        
        // Test cases 11-60: Various lengths and patterns
        String[] anagramPairs = {
            "elbow,below", "study,dusty", "night,thing", "act,cat", "arc,car",
            "evil,live", "heart,earth", "binary,brainy", "adobe,abode", "cinema,iceman"
        };
        
        for (int i = 0; i < 50; i++) {
            String[] pair = anagramPairs[i % anagramPairs.length].split(",");
            if (solution.isAnagram(pair[0], pair[1]) == true) passed++;
            total++;
        }
        
        // Test cases 61-100: Non-anagrams
        String[] nonAnagramPairs = {
            "hello,world", "java,python", "test,best", "code,node", "data,base"
        };
        
        for (int i = 0; i < 40; i++) {
            String[] pair = nonAnagramPairs[i % nonAnagramPairs.length].split(",");
            if (solution.isAnagram(pair[0], pair[1]) == false) passed++;
            total++;
        }
        
        System.out.println("=== Valid Anagram Test Results ===");
        System.out.println("Passed: " + passed + "/" + total);
        System.out.println("Success Rate: " + (100.0 * passed / total) + "%");
        
        // Demo examples
        System.out.println("\n=== Demo Examples ===");
        System.out.println("Input: s=\"anagram\", t=\"nagaram\" -> Output: " + solution.isAnagram("anagram", "nagaram"));
        System.out.println("Input: s=\"rat\", t=\"car\" -> Output: " + solution.isAnagram("rat", "car"));
        System.out.println("Input: s=\"listen\", t=\"silent\" -> Output: " + solution.isAnagram("listen", "silent"));
    }
}