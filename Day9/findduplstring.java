package Day9;

public class findduplstring {

	public static void main(String[] args) {
	      String[] words = {
	              "apple", "banana", "orange",
	              "apple", "kiwi", "banana"
	          };
	          System.out.println("Duplicate strings:");
	          for (int i = 0; i < words.length; i++) {
	              for (int j = i + 1; j < words.length; j++) {
	                  if (words[i].equals(words[j])) {
	                      System.out.println(words[i]);
	                      break;
	                  }
	              }
	          }
	      }
	  }