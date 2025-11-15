package lr1;

import java.util.Arrays;
import java.util.Scanner;

public class Ex9 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String[] monthsWithThirtyDays = {"апрель","июнь","сентябрь","ноябрь"};
        String[] monthsWithThirtyOneDays = {"январь","март","май","июль","август","октябрь","декабрь"};

        System.out.println("Введите название месяца:");
        String mounth = in.nextLine();

        System.out.println("Введите количество дней в этом месяце:");
        Byte daysCount = in.nextByte();

        boolean isThirtyDays = Arrays.stream(monthsWithThirtyDays).anyMatch(mounth.toLowerCase()::equals);
        boolean isThirtyOneDays = Arrays.stream(monthsWithThirtyOneDays).anyMatch(mounth.toLowerCase()::equals);

        if(isThirtyDays == true){
            System.out.println(daysCount==30?
                    "месяц содержит указанное количество дней":
                    "месяц содержит другое количество дней");
        }
        else if(isThirtyOneDays == true){
            System.out.println(daysCount==31?
                    "месяц содержит указанное количество дней":
                    "месяц содержит другое количество дней");
        }
        else if(mounth.toLowerCase().equals("февраль")){
            System.out.println(daysCount==28?
                    "месяц содержит указанное количество дней":
                    "месяц содержит другое количество дней");
        }
        else{
            System.out.println("месяц введен некорректно");
        }
    }
}
