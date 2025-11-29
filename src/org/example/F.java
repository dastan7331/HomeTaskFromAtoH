package org.example;

import java.util.Scanner;

public class F {
    static void taskF(){
        Scanner sc = new Scanner(System.in);
        String sentence = sc.nextLine();

        String[] words = sentence.split(" ");
        String longestWord = "";

        for (int i = 0; i < words.length; i++) {
            if (words[i].length() > longestWord.length()) {
                longestWord = words[i];
            }
        }

        System.out.println(longestWord);
        System.out.println(longestWord.length());

    }
}