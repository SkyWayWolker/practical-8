import java.util.Scanner;

public class Task3MinMaxWord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();

        String[] parts = line.split("\\s+");

        String minWord = null;
        String maxWord = null;

        for (String word : parts) {
            if (word.isEmpty()) continue;
            if (minWord == null || word.length() < minWord.length()) {
                minWord = word;
            }
            if (maxWord == null || word.length() > maxWord.length()) {
                maxWord = word;
            }
        }

        if (minWord != null) {
            System.out.println(minWord + " " + minWord.length());
        }
        if (maxWord != null) {
            System.out.println(maxWord + " " + maxWord.length());
        }
    }
}
