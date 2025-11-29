package org.example;

import java.util.Scanner;

public class G {
    static void taskG(){
        Scanner sc= new Scanner(System.in);
        String sentence = sc.nextLine();
        String[] words= sentence.split(" ");
        System.out.println(words.length);
    }
}