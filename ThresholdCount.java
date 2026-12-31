import java.util.Scanner;
class ThresholdCount {
 public static void main(String[] args) {
  Scanner sc = new Scanner(System.in);
int n = sc.nextInt();
int count = 0;
 for (int i = 1; i <= n; i++) {
 int marks = sc.nextInt();
 if (marks >= 60) {
  count++;
            }
        }

  System.out.println(count);
    }
}