public class Assignment6 {

    // Task 1
    static void welcome() {
        System.out.println("Welcome to Java Training");
    }

    // Task 2
    static int add(int a, int b) {
        return a + b;
    }

    // Task 3
    static void checkEvenOdd(int n) {
        if (n % 2 == 0)
            System.out.println(n + " is Even");
        else
            System.out.println(n + " is Odd");
    }

    // Task 4
    static int findMaximum(int a, int b) {
        return (a > b) ? a : b;
    }

    // Task 5
    static void printTable(int num) {
        for (int i = 1; i <= 10; i++) {
            System.out.println(num + " x " + i + " = " + (num * i));
        }
    }

    // Task 6 - Void Function
    static void displayMessage() {
        System.out.println("This is a void function");
    }

    // Task 6 - Returning Function
    static int square(int n) {
        return n * n;
    }

    public static void main(String[] args) {

        System.out.println("Task 1:");
        welcome();

        System.out.println("\nTask 2:");
        System.out.println("Sum = " + add(10, 20));

        System.out.println("\nTask 3:");
        checkEvenOdd(7);

        System.out.println("\nTask 4:");
        System.out.println("Maximum = " + findMaximum(15, 25));

        System.out.println("\nTask 5:");
        printTable(5);

        System.out.println("\nTask 6:");
        displayMessage();
        System.out.println("Square = " + square(5));

        System.out.println("\nTask 7 Answers:");
        System.out.println("Example A:");
        System.out.println("Parameters: a, b");
        System.out.println("Arguments: 4, 6");

        System.out.println("\nExample B:");
        System.out.println("Parameters: age");
        System.out.println("Arguments: 21");
    }
}

