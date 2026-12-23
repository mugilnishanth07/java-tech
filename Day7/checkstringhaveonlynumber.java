package Day7;
import java.util.regex.*;
public class checkstringhaveonlynumber {

	public static void main(String[] args) {
		String s="12345";
		if(s.matches("[a-zA-Z]+")) {
			System.out.println("Only numbers");
		}else {
			System.out.println("Invalid");
		}

	}

}
