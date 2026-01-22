public class VolumeCalculator {
    public static void main(String[] args) {
        // Create a Sphere object
        Sphere mySphere = new Sphere(5.0);

        // Create a Cylinder object
        Cylinder myCylinder = new Cylinder(3.0, 10.0);

        // Display results
        System.out.println("--- Geometric Volume Calculator ---");
        System.out.printf("Sphere Volume (Radius 5.0): %.2f\n", mySphere.calculateVolume());
        System.out.printf("Cylinder Volume (Radius 3.0, Height 10.0): %.2f\n", myCylinder.calculateVolume());

        // Using encapsulation to update data safely
        mySphere.setRadius(7.5);
        System.out.printf("Updated Sphere Volume (Radius 7.5): %.2f\n", mySphere.calculateVolume());
    }
}