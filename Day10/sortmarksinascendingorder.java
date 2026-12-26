package Day10;
import java.util.*;
public class sortmarksinascendingorder {

	public static void main(String[] args) {
        int[] marks = {85, 45, 90, 30, 65, 75, 50, 95, 25, 80};
        Arrays.sort(marks);
        System.out.println("Ascending order:");
        for (int i = 0; i < marks.length; i++) {
            System.out.print(marks[i] + " ");
        }

	}

}
