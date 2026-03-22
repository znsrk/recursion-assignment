import java.util.Scanner;

public class Task8CheckDigitsInString {
    static boolean onlyDigits(String s, int i) {
        if (i == s.length()) {
            return true;
        }
        char c = s.charAt(i);
        if (c < '0' || c > '9') {
            return false;
        }
        return onlyDigits(s, i + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        System.out.println(onlyDigits(s, 0) ? "Yes" : "No");
    }
}