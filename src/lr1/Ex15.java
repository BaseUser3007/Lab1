package lr1;

import java.util.Scanner;

public class Ex15 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите первое число:");
        int firstValue = in.nextInt();
        System.out.println("Введите второе число:");
        int secondValue = in.nextInt();

        int sum = firstValue + secondValue;
        int difference = firstValue - secondValue;

        System.out.printf("Сумма первого и второго числа: %d \n", sum);
        System.out.printf("Разность первого и второго числа: %d", difference);
    }
}
