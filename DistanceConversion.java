import java.util.Scanner;

class DistanceConversion {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double distanceInFeet = input.nextDouble();

        double feetPerYard = 3;
        double yardsPerMile = 1760;

        double distanceInYards = distanceInFeet / feetPerYard;
        double distanceInMiles = distanceInYards / yardsPerMile;

        System.out.println("The distance in yards is "
                + distanceInYards + " while the distance in miles is "
                + distanceInMiles);

        input.close();
    }
}

