import java.util.Scanner;
public class Assignment4{
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        // task 1 : Primitive data types
        System.out.println("Task 1");
        byte b = 100;
        short s = 20000;
        int i = 50000;
        long l = 100000L;
        float f = 12.5f;
        double d = 99.99;
        char c = 'a';
        boolean flag = true;

        System.out.println("byte = " + b);
        System.out.println("short = " + s);
        System.out.println("int = " + i);
        System.out.println("long = " + l);
        System.out.println("float = " + f);
        System.out.println("double = " + d);
        System.out.println("char = " + c);
        System.out.println("boolean = " + flag);

        // task 2 : characters and escapes

        System.out.println("\nTASK 2");
        System.out.println('A');
        System.out.println('₹');
        System.out.println("Hello\nWorld");
        System.out.println("Java\tProgramming");

        // task 3 : Implicit casting
        System.out.println("\nTask 3");

        int num = 50;
        long longNum = num;
        float floatNum = num;
        double doubleNum = num;

        System.out.println("int = " + num);
        System.out.println("long = " + longNum);
        System.out.println("float = " + floatNum);
        System.out.println("double = " + doubleNum);

        // task 4 : explicit casting
        System.out.println("\nTask 4 ");

        double d1 = 123.99;
        int intVal = (int)d1;
        int bigNum = 130;
        byte byteVal = (byte)bigNum;

        System.out.println("double = " + d1);
        System.out.println("double -> int = " + intVal);
        System.out.println("int = " + bigNum);
        System.out.println("int -> byte = " + byteVal);

        // task 5 : Arithmetic operators

        System.out.println("\nTask 5");

        int a = 20;
        int b2 = 6;

        System.out.println("Sum = " + (a + b2));
        System.out.println("Difference = " + (a - b2));
        System.out.println("Product = " + (a * b2));
        System.out.println("Quotient = " + (a / b2));
        System.out.println("Remainder = " + (a % b2));

        // task 6 : Elegibility check
        System.out.println("\nTASK 6");

        int marks = 60;
        int attendance = 80;

        if (marks >= 50 && attendance >= 75) {
            System.out.println("Eligible");
        } else {
            System.out.println("Not Eligible");
        }

        // task 7 : Grading system
        System.out.println("\nTASK 7");

        System.out.print("Enter Marks: ");
        int gradeMarks = sc.nextInt();

        if (gradeMarks >= 90) {
            System.out.println("Grade A");
        } else if (gradeMarks >= 75) {
            System.out.println("Grade B");
        } else if (gradeMarks >= 50) {
            System.out.println("Grade C");
        } else {
            System.out.println("Fail");
        }

        // task8: switch calculator
        System.out.println("\nTASK 8");

        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");

        System.out.print("Choose Option: ");
        int choice = sc.nextInt();

        System.out.print("Enter First Number: ");
        double n1 = sc.nextDouble();

        System.out.print("Enter Second Number: ");
        double n2 = sc.nextDouble();

        switch (choice) {
            case 1:
                System.out.println("Result = " + (n1 + n2));
                break;

            case 2:
                System.out.println("Result = " + (n1 - n2));
                break;

            case 3:
                System.out.println("Result = " + (n1 * n2));
                break;

            case 4:
                System.out.println("Result = " + (n1 / n2));
                break;

            default:
                System.out.println("Invalid Choice");
        }

        // task 9: Ternary operator
        System.out.println("\nTASK 9");

        String result = (gradeMarks >= 50) ? "Pass" : "Fail";

        System.out.println("Result = " + result);

        sc.close();
    }
}