package day3;

public class maxinarray {

	public static void main(String[] args) {
		
		int arr[]= {10,40,60,50,20};
		int max=arr[0];
		for(int i=1;i<arr.length; i++) {
			if(arr[i]>max) {
				max=arr[i];
			
		}
		
		}
		System.out.print("max =" +max); 
	}

}
