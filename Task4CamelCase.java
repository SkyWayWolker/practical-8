import java.util.Scanner;

public class Task4CamelCase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();
        String[] parts = line.split("[-_]+");
        if (parts.length == 0) {
            System.out.println("");
            return;
        }
        StringBuilder result = new StringBuilder();
        result.append(parts[0].toLowerCase());
        for (int i = 1; i < parts.length; i++) {
            String word = parts[i];
            if (word.isEmpty()) continue;
            String lower = word.toLowerCase();
            String camel = Character.toUpperCase(lower.charAt(0)) + lower.substring(1);
            result.append(camel);
        }
        System.out.println(result.toString());
    }
}
