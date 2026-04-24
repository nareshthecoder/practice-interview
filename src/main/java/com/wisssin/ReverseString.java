package com.wisssin;

public class ReverseString {
    public static void main(String[] args) {
        System.out.println(reverseString("hello world"));

    }

    public static void reverse(String str, int i, StringBuffer rev){

        if(i == 0){
            rev.append(str.charAt(i));
            return;
        }

        reverse(str,i-1,rev.append(str.charAt(i)));
    }

    public static String reverseString(String str){
        StringBuffer br = new StringBuffer();
        reverse(str,str.length()-1,br);
        return br.toString();
    }
}
