import java.util.Scanner;

public class Task1Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();

        String normalized = input.replaceAll("\\s+", "").toLowerCase();

        int i = 0;
        int j = normalized.length() - 1;
        boolean isPalindrome = true;

        while (i < j) {
            if (normalized.charAt(i) != normalized.charAt(j)) {
                isPalindrome = false;
                break;
            }
            i++;
            j--;
        }

        System.out.println(isPalindrome);
    }
}
