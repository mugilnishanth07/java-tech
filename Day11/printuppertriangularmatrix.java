package Day11;

public class printuppertriangularmatrix {

	public static void main(String[] args) {
		int[][] a = {
	            {1, 2, 3},
	            {4, 5, 6},
	            {7, 8, 9}
	        };
	        int n = a.length;
	        System.out.println("Upper Triangular Matrix:");
	        for (int i = 0; i < n; i++) {
	            for (int j = 0; j < n; j++) {
	                if (i <= j) {
	                    System.out.print(a[i][j] + " ");
	                } else {
	                    System.out.print("0 ");
	                }
	            }
	            System.out.println();
	        }

	}

}
