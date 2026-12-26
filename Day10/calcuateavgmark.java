package Day10;

public class calcuateavgmark {
	public static void main(String[] args) {
        int[] marks = {85, 45, 90, 30, 65, 75, 50, 95, 25, 80};
        int sum = 0;
        for (int i = 0; i < marks.length; i++) {
            sum = sum + marks[i];
        }
        double average = (double) sum / marks.length;
        System.out.println("Total marks: " + sum);
        System.out.println("Average marks: " + average);
    }


	}

