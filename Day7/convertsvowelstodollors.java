package Day7;

public class convertsvowelstodollors {

	public static void main(String[] args) {
		String s = "Hello World";
		String result="";
		for(int i=0; i<s.length(); i++) {
			char ch=s.charAt(i);
			if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' || ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U') {
			result=result+"$";
		}else {
			result=result+ch;
		}
	}
   System.out.println(result);
}
}
//String d= "hello";
//String result=s.replaceAll("[aeiouAEIOU]","$");
//System.out.println(result);

//String d= "hello";
//String result=s.replaceAll("[aeiouAEIOU]","#");
//System.out.println(result);