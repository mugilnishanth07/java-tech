package Day10;

public class findthedifferncebetweenhighandlowestmarks {

	public static void main(String[] args) {
        int[] marks = {85, 45, 90, 30, 65, 75, 50, 95, 25, 80};
        int highest = marks[0];
        int lowest = marks[0];
        for (int i = 0; i < marks.length; i++) {
            if (marks[i] > highest) {
                highest = marks[i];
            }
            if (marks[i] < lowest) {
                lowest = marks[i];
            }
        }
        int difference = highest - lowest;
        System.out.println("Highest mark: " + highest);
        System.out.println("Lowest mark: " + lowest);
        System.out.println("Difference: " + difference);

	}

}
