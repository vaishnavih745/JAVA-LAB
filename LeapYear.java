import java.util.Scanner;

class LeapYear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int year = sc.nextInt();

        if (year <= 0) {
            System.out.println("Invalid");
        } else if (year % 400 == 0 ||
                   (year % 4 == 0 && year % 100 != 0)) {
            System.out.println("Leap");
        } else {
            System.out.println("Common");
        }
    }
}