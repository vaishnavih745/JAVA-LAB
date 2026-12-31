import java.util.Scanner;
public class Temperature {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double c = in.nextDouble();
        double f = c*9.0/5+32;
        System.out.println(f);
        in.close();
    }
}
