package com.wisssin.string;

import javax.swing.text.html.parser.Entity;
import java.util.*;
import java.util.stream.Stream;

public class FrequenceOrderOfCharacter {
    public static void main(String[] args) {
        String input = "baadccefff";
        printFrequencyOrder(input);
    }

    /**
     * Prints the characters of the string in the order they appear,
     * along with their frequency.
     *
     * @param str The input string
     */
    public static void printFrequencyOrder(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }

        // Assuming extended ASCII characters
        HashMap<Character, Integer> freq = new HashMap<>();
        // First pass: Count frequencies
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            freq.put(ch, freq.getOrDefault(ch, 0) + 1);
        }

        ArrayList<Map.Entry<Character, Integer>> list = new ArrayList<>(freq.entrySet());
        StringBuffer stringBuffer = new StringBuffer();
        Collections.sort(list, (a, b) -> b.getValue().compareTo(a.getValue()));
        for (Map.Entry<Character, Integer> entry : list) {
            int v = entry.getValue();
            for (int i = 0; i < v; i++) {
               stringBuffer.append(entry.getKey()); // Sort by frequency in descending order
            }
        }

        System.out.println(stringBuffer);

    }

}
