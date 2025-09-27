import java.util.Scanner;
public class MovieRating {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the movie rating count: ");
        int rating = sc.nextInt();

        if (rating > 75000) {
            System.out.println("Rating is out of the world");
        } else if (rating > 45000 && rating < 70000) {
            System.out.println("Rating is best");
        } else if (rating > 25000) {
            System.out.println("Rating is better");
        } else if (rating > 5000) {
            System.out.println("Rating is good");
        } else {
            System.out.println("Rating is too low");
        }

    }
}
