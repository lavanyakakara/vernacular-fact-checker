import java.util.Scanner;

public class FactChecker {

    public static String checkNews(String text) {

        text = text.toLowerCase();

        if (text.contains("fake") || text.contains("rumor") || text.contains("viral")) {
            return "❌ Likely Fake News";
        } else {
            return "✅ Likely Real News";
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter news text:");
        String input = sc.nextLine();

        String result = checkNews(input);

        System.out.println("Result: " + result);

        sc.close();
    }
}