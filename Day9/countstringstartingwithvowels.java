package Day9;

public class countstringstartingwithvowels {
	public static void main(String[] args) {
    String[] words = {
        "apple", "banana", "orange",
        "grapes", "elephant", "umbrella"
    };

    int count = 0;
    for (String word : words) {
        char ch = Character.toLowerCase(word.charAt(0));
        if ("aeiou".indexOf(ch) != -1) {
            count++;
        }
    }
    System.out.println("Strings starting with vowels: " + count);
}
}