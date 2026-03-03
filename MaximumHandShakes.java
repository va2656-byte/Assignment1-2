import java.util.Scanner;

class MaximumHandShakes {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int numberOfStudents = input.nextInt();

        int maximumHandshakes = (numberOfStudents * (numberOfStudents - 1)) / 2;

        System.out.println("The maximum number of possible handshakes are " +
                maximumHandshakes);

        input.close();
    }
}

