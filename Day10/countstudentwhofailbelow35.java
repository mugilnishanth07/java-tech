package Day10;

public class countstudentwhofailbelow35 {

	public static void main(String[] args) {
		  int[] marks = {85, 45, 90, 30, 65, 75, 50, 95, 25, 80};
	        int count = 0;
	        for (int i = 0; i < marks.length; i++) {
	            if (marks[i] < 35) {
	                count++;
	            }
	        }
	        System.out.println("Failed students: " + count);
	    }
	

	}


