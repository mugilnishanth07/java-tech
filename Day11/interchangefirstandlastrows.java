package Day11;

public class interchangefirstandlastrows {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	       int[][] a = {
	               {1, 2, 3},
	               {4, 5, 6},
	               {7, 8, 9}
	           };
	           int rows = a.length;
	           for (int j = 0; j < a[0].length; j++) {
	               int temp = a[0][j];
	               a[0][j] = a[rows - 1][j];
	               a[rows - 1][j] = temp;
	           }
	           System.out.println("Matrix after Interchanging First and Last Rows:");
	           for (int i = 0; i < rows; i++) {
	               for (int j = 0; j < a[i].length; j++) {
	                   System.out.print(a[i][j] + " ");
	               }
	               System.out.println();
	           }
	}

}
