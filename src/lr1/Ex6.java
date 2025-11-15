package lr1;

import java.util.Scanner;

public class Ex6 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите фамилию: ");
        String fName = in.nextLine();

        System.out.println("Введите имя: ");
        String name = in.nextLine();

        System.out.println("Введите отчество: ");
        String sName = in.nextLine();

        System.out.printf("Hello %s %s %s \n", fName, name, sName);
        in.close();
    }
}
