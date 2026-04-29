import java.util.Scanner;

public class week7and8 {

    // Method to calculate the number of handshakes using the formula (n*(n-1))/2
    public static int calculateHandshakes(int numberOfStudents) {
        return (numberOfStudents * (numberOfStudents - 1)) / 2;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int numberOfStudents = sc.nextInt();
        int handshakes = calculateHandshakes(numberOfStudents);
        System.out.println("Maximum number of possible handshakes = " + handshakes);
        sc.close();
    }
}