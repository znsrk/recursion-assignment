import java.util.Scanner;

public class Task7ReverseOutput {
    static String readReverse(Scanner sc, int n) {
        if (n == 0) {
            return "";
        }
        int x = sc.nextInt();
        String rest = readReverse(sc, n - 1);
        if (rest.isEmpty()) {
            return String.valueOf(x);
        }
        return rest + " " + x;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(readReverse(sc, n));
    }
}