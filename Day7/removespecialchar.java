package Day7;
import java.util.regex.*;
public class removespecialchar {

	public static void main(String[] args) {
		String s="Hello@123#java";
		String result=s.replaceAll("[^a-zA-z0-9]","");
  System.out.println(result);
	}

}
