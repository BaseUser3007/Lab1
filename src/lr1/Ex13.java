package lr1;

import java.util.Scanner;

public class Ex13 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите первое число:");
        int firstValue = in.nextInt();
        System.out.println("Введите второе число:");
        int secondValue = in.nextInt();

        int sum = firstValue + secondValue;

        System.out.printf("Сумма первого и второго числа: %d", sum);
    }
}
