package lr1;

import java.util.Scanner;

public class Ex14 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите число:");
        int number = in.nextInt();
        int previousNumber = number-1;
        int nextNumber = number+1;

        double result = Math.pow((double)(number + previousNumber + nextNumber), 2);

        System.out.printf("%d, %d, %d, %.0f", previousNumber, number, nextNumber, result);
    }
}
