
import java.util.Scanner;
public class ArrayAboveMean {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        double sum = 0;

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            sum += arr[i];
        }

        double mean = sum / n;
        int count = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] > mean) {
                count++;
            }
        }

        System.out.println(count);

        sc.close();
    }
}
