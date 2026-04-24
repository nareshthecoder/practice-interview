package com.wisssin.string;

import java.util.Arrays;
import java.util.stream.Collectors;

public class StringSortItsCharacterUsingLamda {
    public static void main(String[] args) {
        String str="hello world";
        System.out.printf("Original String: %s\n",str);
        str= sortString(str);
        System.out.printf("Sor String: %s\n",str);


    }
    public static String sortString(String str){
     String answer = str.chars()
                .mapToObj(c -> (char) c)
                .sorted().map(String::valueOf).collect(Collectors.joining());
        return answer;
    }
}
