
public class ArgDecimalMean {
    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("No numbers supplied");
            return;
        }

        double sum = 0;

        for (int i = 0; i < args.length; i++) {
            double num = Double.parseDouble(args[i]);
            sum += num;
        }

        double mean = sum / args.length;

        System.out.printf("Sum: %.2f%n", sum);
        System.out.printf("Mean: %.2f%n", mean);
    }
}
