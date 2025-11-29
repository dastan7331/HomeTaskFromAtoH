import java.util.Scanner;

public class B {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String input = scan.nextLine();

        int replacementCount = 0;
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < input.length(); i++) {
            char current = input.charAt(i);

            if (current == 'a') {
                result.append('b');
                replacementCount++;
            } else if (current == 'A') {
                result.append('B');
                replacementCount++;
            } else {
                result.append(current);
            }
        }

        System.out.println(result.toString());
        System.out.println(replacementCount);
    }
}