import java.util.Scanner;
public class TimeSplit {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int seconds = in.nextInt();
        System.out.println(seconds / 60);
        System.out.println(seconds % 60);
        in.close();
    }
}

