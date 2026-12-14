import java.util.Scanner;
class MinFinder {
    public void findMin() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter three numbers: ");
        double v1 = input.nextDouble(), v2 = input.nextDouble(), v3 = input.nextDouble();
        input.close();
        System.out.println("Minimum value is: " + min(v1, v2, v3));
    }
    public double min(double n1, double n2, double n3) {
        double m = n1;
        if (n2 < m) m = n2;
        if (n3 < m) m = n3;
        return m;
    }
}
public class MinFinderApp {
    public static void main(String[] args) {
        new MinFinder().findMin();
    }
}
