package Day7;

import java.util.regex.*;

public class regularexperstion {

	public static void main(String[] args) {
		String s="Hello123";
		Pattern p=Pattern.compile("[0-9]+");
        Matcher m=p.matcher(s);
        if(m.find()) {
        	System.out.println("Number Found:" +m.group());
	}

}
}