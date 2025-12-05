import java.util.Scanner;

public class Task5Censorship {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();
        String[] badWords = {"пахлава", "таранька", "Маратик"};
        String censored = line;
        for (String bad : badWords) {
            String pattern = "(?i)\\b" + bad + "\\b";
            censored = censored.replaceAll(pattern, "***");
        }
        System.out.println(censored);
    }
}
