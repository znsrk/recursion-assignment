import java.util.Scanner;

public class Task1PrintDigits {
    static void printDigits(int n) {
        if (n >= 10) {
            printDigits(n / 10);
        }
        System.out.println(n % 10);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Math.abs(sc.nextInt());
        if (n == 0) {
            System.out.println(0);
        } else {
            printDigits(n);
        }
    }
}