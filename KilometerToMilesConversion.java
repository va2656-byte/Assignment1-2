package Weekly-Assignment1_2;

class KilometerToMilesConversion {

    public static void main(String[] args) {

        double distanceInKilometer = 10.8;
        double kmToMileConversionFactor = 1.6;

        double distanceInMiles = distanceInKilometer / kmToMileConversionFactor;

        System.out.println("The distance " + distanceInKilometer + 
                " km in miles is " + distanceInMiles);
    }
}
