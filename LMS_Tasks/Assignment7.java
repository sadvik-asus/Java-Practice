import java.util.Scanner;

public class Assignment7 {
    // Single shared Scanner for all tasks requiring user input
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        task1();
        task2();
        task3();
        task4();
        task5();
        task6();
        task7();
        task8();
        task9();
        task10();
        System.out.println("\nTask 11");
        validate(-5);
        validate(10);
        sc.close();
    }

    // Task 1: Print 1 to 20 using while loop
    static void task1() {
        System.out.println("\nTask 1");
        int i = 1;
        while (i <= 20) {
            System.out.print(i + " ");
            i++;
        }
        System.out.println();
    }

    // Task 2: Print 20 to 1 using do-while loop
    static void task2() {
        System.out.println("\nTask 2");
        int i = 20;
        do {
            System.out.print(i + " ");
            i--;
        } while (i >= 1);
        System.out.println();
    }

    // Task 3: Print even numbers from 2 to 50 using for loop
    static void task3() {
        System.out.println("\nTask 3");
        for (int i = 2; i <= 50; i += 2) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    // Task 4: Print multiples of 5 up to 50 using while loop
    static void task4() {
        System.out.println("\nTask 4");
        int i = 5;
        while (i <= 50) {
            System.out.print(i + " ");
            i += 5;
        }
        System.out.println();
    }

    // Task 5: Sum of first N natural numbers
    static void task5() {
        System.out.println("\nTask 5");
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        System.out.println("Sum = " + sum);
    }

    // Task 6: Menu-driven calculator
    static void task6() {
        System.out.println("\nTask 6");
        int choice;
        do {
            System.out.println("\n1. Add");
            System.out.println("2. Subtract");
            System.out.println("3. Multiply");
            System.out.println("4. Exit");

            System.out.print("Choice: ");
            choice = sc.nextInt();

            if (choice >= 1 && choice <= 3) {
                System.out.print("Enter two numbers: ");
                int a = sc.nextInt();
                int b = sc.nextInt();
                switch (choice) {
                    case 1:
                        System.out.println("Result = " + (a + b));
                        break;
                    case 2:
                        System.out.println("Result = " + (a - b));
                        break;
                    case 3:
                        System.out.println("Result = " + (a * b));
                        break;
                }
            } else if (choice != 4) {
                System.out.println("Invalid choice. Please enter 1-4.");
            }
        } while (choice != 4);
    }

    // Task 7: Nested while loop pattern
    static void task7() {
        System.out.println("\nTask 7");
        int i = 1;
        while (i <= 3) {
            int j = 1;
            while (j <= 3) {
                System.out.print(i + " ");
                j++;
            }
            System.out.println();
            i++;
        }
    }

    // Task 8: Multiplication tables from 2 to 4
    static void task8() {
        System.out.println("\nTask 8");
        int num = 2;
        while (num <= 4) {
            System.out.println("Table of " + num);
            for (int i = 1; i <= 5; i++) {
                System.out.println(num + " x " + i + " = " + (num * i));
            }
            num++;
        }
    }
    // Task 9: Demonstrating break statement
    static void task9() {
        System.out.println("\nTask 9");
        for (int i = 1; i <= 10; i++) {
            if (i == 7) {
                break;
            }
            System.out.print(i + " ");
        }
        System.out.println();
    }
    // Task 10: Demonstrating continue statement
    static void task10() {
        System.out.println("\nTask 10");

        for (int i = 1; i <= 10; i++) {
            if (i % 3 == 0) {
                continue;
            }
            System.out.print(i + " ");
        }
        System.out.println();
    }
    // Task 11: Demonstrating early return
    static void validate(int num) {
        if (num < 0) {
            System.out.println("Invalid");
            return;
        }
        System.out.println("Valid number");
    }
}