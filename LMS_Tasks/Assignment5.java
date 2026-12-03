public class Assignment5 {
    public static void main(String[] args) {

        // Task 1: 1 to 50 using while
        System.out.println("Task 1:");
        int i = 1;
        while (i <= 50) {
            System.out.print(i + " ");
            i++;
        }

        // Task 2: 50 to 1 using do-while
        System.out.println("\n\nTask 2:");
        i = 50;
        do {
            System.out.print(i + " ");
            i--;
        } while (i >= 1);

        // Task 3: Even numbers
        System.out.println("\n\nTask 3:");
        for (i = 2; i <= 50; i += 2) {
            System.out.print(i + " ");
        }

        // Task 4: Odd numbers
        System.out.println("\n\nTask 4:");
        i = 1;
        while (i <= 50) {
            System.out.print(i + " ");
            i += 2;
        }

        // Task 5: Table of 8
        System.out.println("\n\nTask 5:");
        int num = 8;
        for (i = 1; i <= 10; i++) {
            System.out.println(num + " x " + i + " = " + (num * i));
        }

        // Task 6: Sum 1 to 10
        System.out.println("\nTask 6:");
        int sum = 0;
        for (i = 1; i <= 10; i++) {
            sum += i;
        }
        System.out.println("Sum = " + sum);

        // Task 7: Break at 25
        System.out.println("\nTask 7:");
        for (i = 1; i <= 50; i++) {
            if (i == 25)
                break;
            System.out.print(i + " ");
        }

        // Task 8: Continue, skip multiples of 3
        System.out.println("\n\nTask 8:");
        for (i = 1; i <= 30; i++) {
            if (i % 3 == 0)
                continue;
            System.out.print(i + " ");
        }
    }
}