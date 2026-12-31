import java.util.Scanner;
class StudentGrade{
public static void main(String[]args){
Scanner in = new Scanner(System.in);
System.out.println("Enter number of subjects:");
int n = in.nextInt();
int total = 0;
for (int i = 1; i <= n; i++) {
System.out.print("Enter marks for subject " + i + ": ");
int marks = in.nextInt();
total = total + marks;
}

double percentage = (double) total / (n*100)*100;
System.out.println("Total Marks: " + total);
System.out.println("Percentage: " + percentage + "%");
if (percentage >=90) {
            System.out.println("Grade: O");
        }
        else if (percentage >= 80) {
            System.out.println("Grade: A+");
        }
        else if (percentage >= 70) {
            System.out.println("Grade: A");
        }
        else if (percentage >= 60) {
            System.out.println("Grade: B+");
        }
        else if (percentage >= 50) {
            System.out.println("Grade: B");
        }
        else if (percentage >= 40) {
            System.out.println("Grade: C");
        }
        else {
            System.out.println("Grade: Fail");
        }
        in.close();
     }
}



