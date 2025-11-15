package lr1;

import java.util.Scanner;

public class Ex8 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Введите название текущего дня недели:");
        String dayOfWeek = in.nextLine();

        System.out.println("Введите название месяца:");
        String mounth = in.nextLine().toLowerCase();

        if(mounth.equals("май"))
            mounth = mounth.substring(0, mounth.length() - 1) + "я";
        else if (mounth.equals("август") || mounth.equals("март"))
            mounth = mounth + "а";
        else
            mounth = mounth.substring(0, mounth.length() - 1) + "я";

        System.out.println("Введите дату (номер дня в месяце):");
        byte date = in.nextByte();

        System.out.printf("Сегодня: %s, %d %s\n", dayOfWeek, date, mounth);
        in.close();
    }
}
