package Day9;

public class searchforduplpatistring {

	public static void main(String[] args) {
		   String[] words = {
		            "apple", "banana", "orange", "grapes", "kiwi"
		        };
		        String search = "banana";
		        boolean found = false;
		        for (String word : words) {
		            if (word.equals(search)) {
		                found = true;
		                break;
		            }
		        }
		        if (found) {
		            System.out.println(search + " found");
		        } else {
		            System.out.println(search + " not found");
		        }
		    }
		}