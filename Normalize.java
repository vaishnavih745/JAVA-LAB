import java.util.Scanner;
public class Normalize {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double x = in.nextDouble();
        double min = in.nextDouble();
        double max = in.nextDouble();
        double result = (x-min)/(max-min);
        System.out.println(result);
        in.close();
    }
}