import java.util.Scanner;

class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double a = sc.nextDouble();
        double b = sc.nextDouble();

        int choice = sc.nextInt();

        if (choice == 1) {
            System.out.println(a + b);
        } else if (choice == 2) {
            if (b == 0) {
                System.out.println("Zero divisor");
            } else {
                System.out.println(a / b);
            }
        } else {
            System.out.println("Invalid choice");
        }
    }
}