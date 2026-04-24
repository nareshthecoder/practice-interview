package com.wisssin.prefixsum;

/**
 * Given a string S containing only lowercase alphabets,
 * find how many pairs (i, j) exist such that s[i] == s[j] where i < j.
 *
 * Approach: Traverse from right to left.
 * Maintain a count of each character seen so far (to the right).
 * When we encounter character c, all previously seen c's form valid pairs.
 * Add count[c] to answer, then increment count[c].
 *
 * TC: O(N)  SC: O(1) (26 characters)
 */
public class CountEqualCharPairs {

    public static int countPairs(String s) {
        if (s == null || s.length() < 2) {
            return 0;
        }

        int[] count = new int[26];
        int ans = 0;

        // Traverse right to left
        for (int i = s.length() - 1; i >= 0; i--) {
            int c = s.charAt(i) - 'a';
            ans += count[c];
            count[c]++;
        }

        return ans;
    }

    public static void main(String[] args) {
        // Example 1: "abcgag" -> pairs: (0,4) a-a, (3,4) g-g? Let's check
        // s = "a b c g a g"
        //      0 1 2 3 4 5
        // Pairs with same char: (0,4) both 'a', (3,5) both 'g' -> 2
        String s1 = "abcgag";
        System.out.println("Pairs in \"" + s1 + "\": " + countPairs(s1));

        // Example 2: "acdgag"
        String s2 = "acdgag";
        System.out.println("Pairs in \"" + s2 + "\": " + countPairs(s2));

        // Example 3: "bacggaag"
        String s3 = "bacggaag";
        System.out.println("Pairs in \"" + s3 + "\": " + countPairs(s3));

        // Example 4: "addgagafe"
        String s4 = "addgagafe";
        System.out.println("Pairs in \"" + s4 + "\": " + countPairs(s4));
    }
}
