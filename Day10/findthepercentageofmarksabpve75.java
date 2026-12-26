package Day10;

public class findthepercentageofmarksabpve75 {

	public static void main(String[] args) {
		int[] marks = {85, 45, 90, 30, 65, 75, 50, 95, 25, 80};
        int count = 0;
        for (int i = 0; i < marks.length; i++) {
            if (marks[i] > 75) {
                count++;
            }
        }
        double percentage = (double) count / marks.length * 100;
        System.out.println("Students above 75: " + count);
        System.out.println("Percentage: " + percentage + "%");
	}

}
