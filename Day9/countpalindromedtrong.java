package Day9;

public class countpalindromedtrong {

	public static void main(String[] args) {
        String[] words = {
            "madam", "apple", "level", "banana", "radar"
        };

        int count = 0;
        for (String word : words) {
            String reverse = "";
            for (int i = word.length() - 1; i >= 0; i--) {
                reverse = reverse + word.charAt(i);
            }
            if (word.equals(reverse)) {
                count++;
            }
        }
        System.out.println("Palindrome strings count: " + count);
    }
}