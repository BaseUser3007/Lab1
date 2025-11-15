package lr1;

import java.util.Scanner;

public class Ex11 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Введите имя: ");
        String name = in.nextLine();

        System.out.print("Введите год рождения: ");
        int year = in.nextInt();
        year = 2025 - year;

        if(year % 10 == 1 && year != 11)
            System.out.printf("%s, %d год", name, year);
        else if(year % 10 == 2 && year != 12 || year % 10 == 3 && year != 13 || year % 10 == 4 && year != 14)
            System.out.printf("%s, %d года", name, year);
        else
            System.out.printf("%s, %d лет", name, year);
    }
}
