import java.util.Scanner ;
import java.util.Locale ;
public class SimpleInterest {
public static void main ( String[] args ) {
Scanner in = new Scanner ( System.in ).useLocale(Locale.US) ;
double p = in.nextDouble() , r = in.nextDouble() , t = in.nextDouble() ;
double si = p * r * t / 100.0;
System.out.printf(Locale.US,"Interest:%.2f% nAmount:%.2f%n",si,p+si);
in.close() ;
}
}