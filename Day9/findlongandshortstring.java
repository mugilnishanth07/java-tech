package Day9;

public class findlongandshortstring {

	public static void main(String[] args) {
	      String[] words = {
	              "apple", "banana", "orange",
	              "kiwi", "elephant"
	          };
	          String longest = words[0];
	          String shortest = words[0];
	          for (String word : words) {
	              if (word.length() > longest.length()) {
	                  longest = word;
	              }
	              if (word.length() < shortest.length()) {
	                  shortest = word;
	              }
	          }
	          System.out.println("Longest string: " + longest);
	          System.out.println("Shortest string: " + shortest);
	      }
	  }
