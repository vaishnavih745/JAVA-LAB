import java.util.Scanner;
public class Bill {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double price = in.nextDouble();
        int quantity = in.nextInt();
        double discount = in.nextDouble();
        double total = price*quantity;
        double finalBill = total-(total*discount/100);
        System.out.println(finalBill);
        in.close();
    }
}

