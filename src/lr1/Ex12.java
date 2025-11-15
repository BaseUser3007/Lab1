package lr1;

import java.util.Scanner;

public class Ex12 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите возраст:");
        int yearsOld = in.nextInt();
        int year = 2025 - yearsOld;

        System.out.printf("Вы родились в %d году", year);
    }
}
