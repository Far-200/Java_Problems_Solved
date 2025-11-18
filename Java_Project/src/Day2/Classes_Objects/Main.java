package Day2.Classes_Objects;

import java.util.Scanner;

class Shape {

    int length, breadth, height, radius;

    Shape() {
    }

    Shape(int length, int breadth, int height) {
        this.length = length;
        this.breadth = breadth;
        this.height = height;
    }

    Shape(int radius) {
        this.radius = radius;
    }

    Shape(int radius, int height) {
        this.radius = radius;
        this.height = height;
    }

    public Integer calculateAreaOfCube() {
        return 6 * (length * breadth);
    }

    public float calculateAreaOfSphere() {
        return (float) (4 * 3.14 * radius * radius);
    }

    public float calculateAreaOfCylinder() {
        return (float) (2 * 3.14 * radius * (radius + height));
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Cube");
        System.out.println("2. Sphere");
        System.out.println("3. Cylinder");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                System.out.print("Enter length: ");
                int l = sc.nextInt();
                System.out.print("Enter breadth: ");
                int b = sc.nextInt();
                System.out.print("Enter height: ");
                int h = sc.nextInt();

                Shape cube = new Shape(l, b, h);
                System.out.println("Area of Cube: " + cube.calculateAreaOfCube());
                break;

            case 2:
                System.out.print("Enter radius: ");
                int r = sc.nextInt();

                Shape sphere = new Shape(r);
                System.out.println("Area of Sphere: " + sphere.calculateAreaOfSphere());
                break;

            case 3:
                System.out.print("Enter radius: ");
                int rc = sc.nextInt();
                System.out.print("Enter height: ");
                int hc = sc.nextInt();

                Shape cylinder = new Shape(rc, hc);
                System.out.println("Area of Cylinder: " + cylinder.calculateAreaOfCylinder());
                break;

            default:
                System.out.println("Invalid Choice!");
        }

        sc.close();
    }
}
