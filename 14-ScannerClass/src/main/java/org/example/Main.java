package org.example;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("1 -> 8520 Умовний оператор - 1");
        System.out.println("2 -> 4817 Прямокутник");
        System.out.println("3 ->  8954 Вивести масив 2");
        System.out.print("Choose option (1, 2 or 3): ");

        int choice = in.nextInt();

        switch (choice) {
            case 1:
                someFunction();
                break;
            case 2:
                rectangle();
                break;
            case 3:
                reverseArray();
                break;
            default:
                System.out.println("Invalid option");
                break;
        }
    }

    public static void someFunction() {
        Scanner in = new Scanner(System.in);
        int x = in.nextInt();
        int y;

        if (x < 5) {
            y = x * x - 3 * x + 4;
        } else {
            y = x + 7;
        }

        System.out.println(y);
    }

    public static void rectangle() {
        Scanner in = new Scanner(System.in);
        while (in.hasNextInt()) {
            int x = in.nextInt();
            int y = in.nextInt();
            System.out.print(2 * x + 2 * y);
            System.out.print(" ");
            System.out.println(x * y);
        }
    }

    public static void reverseArray() {
        Scanner in = new Scanner(System.in);
        int length = in.nextInt();
        int[] array = new int[100];

        for (int i = 0; i < length; i++) {
            array[i] = in.nextInt();
        }

        for (int i = length - 1; i >= 0; i--) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }
}