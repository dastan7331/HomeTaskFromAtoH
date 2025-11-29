package org.example;

import java.util.Scanner;

public class H {
    static void  taskH() {
        Scanner sc = new Scanner(System.in);
        String word = sc.nextLine();
        boolean isPalindrome = true;
        int length = word.length();
        for (int i = 0; i < length/2; i++) {
            if (word.charAt(i) !=word.charAt(length-1-i)){
                isPalindrome=false;
                break;
            }
        }
        if (isPalindrome) {
            System.out.println("yes");
        }else {
            System.out.println("no");
        }
    }
}