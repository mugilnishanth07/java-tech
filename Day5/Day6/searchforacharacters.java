package Day6;

public class searchforacharacters {

	public static void main(String[] args) {
		String s="Hello";
		char ch='e';
		boolean foun=false;
		for(int i=0;i<s.length(); i++) {
			if(s.charAt(i)==ch) {
			foun=true;
			break;
			}
		}
			if(foun==true) {
	       System.out.println("Character is Found");
           }else {
	       System.out.println("not found");
          }
	}
}


