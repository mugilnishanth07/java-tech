package Day7;
import java.util.regex.*;
import java.util.*;
public class vailedemailadders {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter email adders");
		String email=sc.nextLine();
		if(email.matches("[a-z0-9._%+-}+@{a-z0-9.-]+\\.[a-z]{2,}")) {
         System.out.println("valid email adders");
       }
	else {
    	   System.out.println("Invalid");
		
	}

	}
}

