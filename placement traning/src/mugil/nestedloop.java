package mugil;

public class nestedloop {

	public static void main(String[] args) {
	for(int i=0; i<=5; i++) {
		for(int j=1;j<=5-i; j++) {
			System.out.print(" ");
		}
		for(int k=1; k<=1*i-1; k++) {
		System.out.print("1,2,3,4,5 ");	
	}
		System.out.println();
	}

}
}