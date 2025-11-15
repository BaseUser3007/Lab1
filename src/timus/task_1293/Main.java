package timus.task_1293;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int N = in.nextInt(),A = in.nextInt(),B = in.nextInt();

        int result = N * A * B * 2;

        System.out.println(result);
    }
}
