package com.wisssin;

import java.util.HashSet;

public class MaxSubStringWithOutRepeatingCharacter {
    public static void main(String[] args) {
        String s = "abcabcbb";
        int n = s.length();
        int left = 0;
        int right = 0;
        HashSet<Character> set = new HashSet<>();
        int max = 0;

        for (; right < n; right++) {
            while (set.contains(s.charAt(right))) {
                set.remove(s.charAt(left));
                left++;
            }
            set.add(s.charAt(right));
            max = Math.max(max, right - left + 1);
        }

        System.out.printf("Max length of substring without repeating characters is: %d\n", max);
    }
}
