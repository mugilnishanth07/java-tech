package Day9;
import java.util.Arrays;
public class sortstringalpha {

	public static void main(String[] args) {
		   String[] words = {
		            "orange", "apple", "banana", "grapes", "kiwi"
		        };
		        Arrays.sort(words);
		        System.out.println("Sorted strings:");
		        for (String word : words) {
		            System.out.println(word);
		        }
		    }
		}