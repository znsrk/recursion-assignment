import java.util.Scanner;

public class Task9CountCharacters {
    static int countChars(String s, int i) {
        if (i == s.length()) {
            return 0;
        }
        return 1 + countChars(s, i + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(countChars(s, 0));
    }
}