package Weekly-Assignment1_2;

import java.util.Scanner;

class KilometerToMilesUserInput {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double kilometer;
        double kmToMileConversionFactor = 1.6;

        kilometer = input.nextDouble();

        double miles = kilometer / kmToMileConversionFactor;

        System.out.println("The total miles is " + miles +
                " mile for the given " + kilometer + " km");
    }
}