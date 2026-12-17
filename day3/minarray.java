package day3;

public class minarray {

	public static void main(String[] args) {
		
		int arr[]= {10,40,60,50,20};
		int min=arr[0];
		for(int i=1;i<arr.length; i++) {
			if(arr[i]<min) {
				min=arr[i];
				}
		}
		System.out.print("min value =" + min); 
		
	}

}
