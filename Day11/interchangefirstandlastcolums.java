package Day11;

public class interchangefirstandlastcolums {

	public static void main(String[] args) {
        int[][] a = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        int rows = a.length;
        for (int i = 0; i < rows; i++) {
            int temp = a[i][0];
            a[i][0] = a[i][a[i].length - 1];
            a[i][a[i].length - 1] = temp;
        }
        System.out.println("Matrix after Interchanging First and Last Columns:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < a[i].length; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }

	}

}
