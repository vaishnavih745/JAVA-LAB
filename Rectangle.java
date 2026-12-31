import java.util.Scanner;
public class Rectangle{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double length = in.nextDouble();
        double width = in.nextDouble();
        System.out.println(length*width);
        System.out.println(2 *(length+width));
        in.close();
    }
}
