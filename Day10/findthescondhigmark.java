package Day10;
import java.util.*;
public class findthescondhigmark {

	public static void main(String[] args) {
        int[] marks = {85, 45, 90, 30, 65, 75, 50, 95, 25, 80};
        Arrays.sort(marks);
        int secondHighest = marks[marks.length - 2];
        System.out.println("Second highest mark: " + secondHighest);

	}

}
