package Day11;

public class findthesumofdiagonalelement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	     int[][] a = {
	             {5, 0, 0},
	             {0, 8, 0},
	             {0, 0, 3}
	         };
	         int n = a.length;
	         boolean isDiagonal = true;
	         for (int i = 0; i < n; i++) {
	             for (int j = 0; j < n; j++) {
	                 if (i != j && a[i][j] != 0) {
	                     isDiagonal = false;
	                 }
	             }
	         }
	         if (isDiagonal) {
	             System.out.println("Diagonal Matrix");
	         } else {
	             System.out.println("Not a Diagonal Matrix");
	         }
	}

}
