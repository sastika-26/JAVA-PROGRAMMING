import java.util.Scanner;

class Vehicle {
    String brand;
    int speed;

    Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed);
    }
}

class Car extends Vehicle {
    int numberOfDoors;

    Car(String brand, int speed, int numberOfDoors) {
        super(brand, speed);
        this.numberOfDoors = numberOfDoors;
    }

    @Override
    void displayDetails() {
        System.out.println("Car Details:");
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed);
        System.out.println("Number of Doors: " + numberOfDoors);
    }
}

class Bike extends Vehicle {
    String bikeType;

    Bike(String brand, int speed, String bikeType) {
        super(brand, speed);
        this.bikeType = bikeType;
    }

    @Override
    void displayDetails() {
        System.out.println("Bike Details:");
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed);
        System.out.println("Bike Type: " + bikeType);
    }
}

public class vehicles {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter car brand: ");
        String carBrand = sc.nextLine();

        System.out.print("Enter car speed: ");
        int carSpeed = sc.nextInt();

        System.out.print("Enter number of doors: ");
        int doors = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter bike brand: ");
        String bikeBrand = sc.nextLine();

        System.out.print("Enter bike speed: ");
        int bikeSpeed = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter bike type: ");
        String type = sc.nextLine();

        Vehicle v1 = new Car(carBrand, carSpeed, doors);
        Vehicle v2 = new Bike(bikeBrand, bikeSpeed, type);

        System.out.println();
        v1.displayDetails();

        System.out.println();
        v2.displayDetails();

        sc.close();
    }
}