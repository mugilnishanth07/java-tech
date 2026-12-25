package Day9;

public class countstringhavemorethan5char {

	public static void main(String[] args) {
        String[] words = {
            "apple", "banana", "orange",
            "kiwi", "elephant"
        };
        int count = 0;
        for (String word : words) {

            if (word.length() > 5) {
                count++;
            }
        }
        System.out.println("Strings having more than 5 characters: " + count);
    }
}
