import java.util.Scanner;

public class Calculator {

    public static void main(String[] args) {
        Scanner scanNumbers = new Scanner(System.in);
        System.out.println("Напиши два числа");

        int number1 = scanNumbers.nextInt();
        int number2 = scanNumbers.nextInt();

        System.out.println("Выбери действие");

        Scanner scanAction = new Scanner(System.in);
        String mathAction = scanAction.nextLine();

        if (mathAction.equals("+")) {
            System.out.println(plusAct(number1, number2));
        } else if (mathAction.equals("-")) {
            System.out.println(minusAct(number1, number2));
        } else if (mathAction.equals("*")) {
            System.out.println(multiplyAct(number1, number2));
        } else if (mathAction.equals("/")) {
            System.out.println(divideAct(number1, number2));
        }
    }

    public static int plusAct(int firstNum, int secNum) {

        int result = firstNum + secNum;

        return result;
    }

    public static int minusAct(int firstNum, int secNum) {

        int result = firstNum - secNum;

        return result;
    }

    public static int multiplyAct(int firstNum, int secNum) {

        int result = firstNum * secNum;

        return result;
    }

    public static int divideAct(int firstNum, int secNum) {

        int result = firstNum / secNum;

        return result;
    }
}
