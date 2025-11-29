import java.util.Scanner;

public class A {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String str = scan.nextLine();

        int count = 0;
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char current = str.charAt(i);

            if (current == 'a') {
                result.append('b');
                count++;
            } else {
                result.append(current);
            }
        }

        System.out.println(result);
        System.out.println(count);
    }
}