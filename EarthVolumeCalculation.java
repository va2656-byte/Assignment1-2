package Weekly-Assignment1_2;

class EarthVolumeCalculation {

    public static void main(String[] args) {

        double radiusInKm = 6378;
        double pi = 3.141592653589793;
        double kmToMileConversionFactor = 1.6;

        double volumeInCubicKm = (4.0 / 3.0) * pi * Math.pow(radiusInKm, 3);

        double radiusInMiles = radiusInKm / kmToMileConversionFactor;
        double volumeInCubicMiles = (4.0 / 3.0) * pi * Math.pow(radiusInMiles, 3);

        System.out.println("The volume of earth in cubic kilometers is " +
                volumeInCubicKm + " and cubic miles is " + volumeInCubicMiles);
    }
}
