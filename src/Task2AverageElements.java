import java.util.Scanner;

public class Task2AverageElements {
    static double readAndSum(Scanner sc, int n) {
        if (n == 0) {
            return 0;
        }
        return sc.nextDouble() + readAndSum(sc, n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n == 0) {
            System.out.println(0);
            return;
        }
        double sum = readAndSum(sc, n);
        System.out.println(sum / n);
    }
}