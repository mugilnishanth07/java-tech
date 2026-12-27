package Day11;

public class checkwheatheramatrixisanidentifymatrix {

	public static void main(String[] args) {
	     int[][] a = {
	             {1, 0, 0},
	             {0, 1, 0},
	             {0, 0, 1}
	         };
	         int n = a.length;
	         boolean isIdentity = true;
	         for (int i = 0; i < n; i++) {
	             for (int j = 0; j < n; j++) {
	                 if (i == j && a[i][j] != 1) {
	                     isIdentity = false;
	                 }
	                 if (i != j && a[i][j] != 0) {
	                     isIdentity = false;
	                 }
	             }
	         }
	         if (isIdentity) {
	             System.out.println("Identity Matrix");
	         } else {
	             System.out.println("Not an Identity Matrix");
	         }

	}

}
