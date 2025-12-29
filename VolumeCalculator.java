// Class with encapsulated data
class Volume {

    // Private data members
    private double length;
    private double width;
    private double height;
    private double radius;

    // Setter methods
    public void setCuboid(double l, double w, double h) {
        length = l;
        width = w;
        height = h;
    }

    public void setCube(double side) {
        length = side;
    }

    public void setSphere(double r) {
        radius = r;
    }

    // Getter methods (volume calculations)
    public double getCuboidVolume() {
        return length * width * height;
    }

    public double getCubeVolume() {
        return length * length * length;
    }

    public double getSphereVolume() {
        return (4.0 / 3.0) * Math.PI * radius * radius * radius;
    }
}

// Main class
public class VolumeCalculator {

    public static void main(String[] args) {

        Volume v = new Volume();

        // Cuboid
        v.setCuboid(5, 4, 3);
        System.out.println("Volume of Cuboid = " + v.getCuboidVolume());

        // Cube
        v.setCube(4);
        System.out.println("Volume of Cube = " + v.getCubeVolume());

        // Sphere
        v.setSphere(3);
        System.out.println("Volume of Sphere = " + v.getSphereVolume());
    }
}
