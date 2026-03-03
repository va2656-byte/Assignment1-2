import java.util.Scanner;

class PoundsToKilogramsConversion {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double weightInPounds = input.nextDouble();

        double poundToKilogramFactor = 2.2;
        double weightInKilograms = weightInPounds / poundToKilogramFactor;

        System.out.println("The weight of the person in pounds is " +
                weightInPounds + " and in kg is " +
                weightInKilograms);

        input.close();
    }
}

