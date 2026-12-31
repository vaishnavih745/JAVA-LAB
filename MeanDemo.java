import java.util.Scanner ;
import java.util.Locale ;
public class MeanDemo {
public static void main ( String[] args ) {
Scanner in = new Scanner ( System.in ).useLocale(Locale.US) ;
double a = in.nextDouble() , b = in.nextDouble() , c = in.nextDouble() ;
double sum = a + b + c ;
System.out.printf(Locale.US,"Sum:%.2f%nMean:%.2f%n",sum ,sum / 3.0) ;
in.close();
}
}