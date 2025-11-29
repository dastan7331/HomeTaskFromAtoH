package org.example;

import java.util.Scanner;

public class E {
    static void TaskE(){
        Scanner sc = new Scanner(System.in);
        String word = sc.nextLine();

        String[] words = word.split(" ");
        String lastWord = words[words.length - 1];

        System.out.println(lastWord);    }
}