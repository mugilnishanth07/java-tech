package Day9;

public class convartallstringintouppercase {

	public static void main(String[] args) {

        String[] words = {
            "apple", "banana", "orange", "grapes", "kiwi"
        };
        System.out.println("Uppercase strings:");
        for (String word : words) {
            System.out.println(word.toUpperCase());
        }
    }
}