package lr1;

import java.util.Scanner;

public class Ex7 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите имя: ");
        String name = in.nextLine();

        System.out.println("Введите возраст: ");
        short age = in.nextShort();

        System.out.printf("Ваше имя: %s \n\rВаш возраст  %d \n", name, age);
        in.close();
    }
}
