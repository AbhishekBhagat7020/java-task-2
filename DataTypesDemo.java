import java.util.Scanner;

public class DataTypesDemo {

    // Static variable (class-level)
    static String institute = "Java Internship";

    // Instance variable
    int instanceVar = 100;

    public static void main(String[] args) {

        // Local variables (primitive data types)
        byte b = 10;           // 1 byte
        short s = 200;         // 2 bytes
        int i = 1000;          // 4 bytes
        long l = 50000L;       // 8 bytes
        float f = 12.5f;       // 4 bytes
        double d = 99.99;      // 8 bytes
        char c = 'A';          // 2 bytes
        boolean flag = true;   // true/false

        // Display primitive data types
        System.out.println("Primitive Data Types:");
        System.out.println("byte: " + b);
        System.out.println("short: " + s);
        System.out.println("int: " + i);
        System.out.println("long: " + l);
        System.out.println("float: " + f);
        System.out.println("double: " + d);
        System.out.println("char: " + c);
        System.out.println("boolean: " + flag);

        Scanner sc = new Scanner(System.in);

        // User input
        System.out.print("\nEnter first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        // Arithmetic operations
        System.out.println("\nArithmetic Operations:");
        System.out.println("Addition: " + (num1 + num2));
        System.out.println("Subtraction: " + (num1 - num2));
        System.out.println("Multiplication: " + (num1 * num2));

        // Division check
        if (num2 != 0) {
            System.out.println("Division: " + (num1 / num2));
        } else {
            System.out.println("Division not possible (divide by zero)");
        }

        // Type casting
        double result = (double) num1 / num2; // explicit casting
        System.out.printf("Division with type casting: %.2f%n", result);

        // Variable scope demo
        DataTypesDemo obj = new DataTypesDemo();
        System.out.println("\nStatic Variable: " + institute);
        System.out.println("Instance Variable: " + obj.instanceVar);

        sc.close();
    }
}
