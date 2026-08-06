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
            System.out.println("Ответ: " + plusAct(number1, number2));
        } else if (mathAction.equals("-")) {
            System.out.println("Ответ: " + minusAct(number1, number2));
        } else if (mathAction.equals("*")) {
            System.out.println("Ответ: " + multiplyAct(number1, number2));
        } else if (mathAction.equals("/")) {
            System.out.println("Ответ: " + divideAct(number1, number2));
        } else if (mathAction.equals("^")) {
            System.out.println("Ответ: " + degreeAct(number1, number2));
        } else {
            System.out.println("Ошибка, такого действия не существует");
        }
    }

    public static int plusAct(int firstNum, int secNum) {

        return firstNum + secNum;
    }

    public static int minusAct(int firstNum, int secNum) {

        return firstNum - secNum;
    }

    public static int multiplyAct(int firstNum, int secNum) {

        return firstNum * secNum;
    }

    public static int divideAct(int firstNum, int secNum) {

        return firstNum / secNum;
    }

    public static double degreeAct(int firstNum, int secNum) {

        return Math.pow(firstNum, secNum);
    }

}
