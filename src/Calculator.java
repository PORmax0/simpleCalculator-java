import java.util.Scanner;

public class Calculator {

    public static void main(String[] args) {

        Scanner console = new Scanner(System.in);

        String firstNumber = console.nextLine();
        String secondNumber = console.nextLine();
        String action = console.nextLine();

        int n1 = Integer.parseInt(firstNumber);
        int n2 = Integer.parseInt(secondNumber);

        if (action.equals("+")) {
            System.out.println(n1 + n2);
        } else if (action.equals("-")) {
            System.out.println(n1 - n2);
        } else if (action.equals("*")) {
            System.out.println(n1 * n2);
        } else if (action.equals("/")) {
            System.out.println(n1 / n2);
        }
    }
}
