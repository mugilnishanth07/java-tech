package Day9;

public class countstringendingwithaparticularchar {
	    public static void main(String[] args) {
	        String[] words = {
	            "apple", "banana", "orange",
	            "grape", "kiwi"
	        };
	        char ch = 'e';
	        int count = 0;
	        for (String word : words) {
	            if (word.charAt(word.length() - 1) == ch) {
	                count++;
	            }
	        }
	        System.out.println("Strings ending with " + ch + ": " + count);
	    }
	}
