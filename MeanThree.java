import java.util.Scanner;
public class MeanThree {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int b = in.nextInt();
        int c = in.nextInt();
        double mean =(a+b+c)/3.0;
        System.out.println(mean);
        in.close();
    }
}