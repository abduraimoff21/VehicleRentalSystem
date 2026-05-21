import java.util.Scanner;

/**
 * Vehicle Information System for a car rental agency.
 * Demonstrates use of interfaces to enforce common behavior across different vehicle types.
 * 
 * @author Student
 * @version 1.0
 */
public class VehicleRentalSystem {

    // ======================== INTERFACES ========================
    
    /**
     * Core Vehicle interface that all vehicle types must implement.
     * Provides methods to retrieve basic vehicle information.
     */
    interface Vehicle {
        /** @return the make (manufacturer) of the vehicle */
        String getMake();
        /** @return the model name of the vehicle */
        String getModel();
        /** @return the year of manufacture */
        int getYear();
    }
    
    /**
     * Additional interface for car-specific properties.
     */
    interface CarVehicle {
        /** @return number of doors (2, 4, etc.) */
        int getNumberOfDoors();
        /** @return fuel type (petrol, diesel, electric) */
        String getFuelType();
        /** Sets the number of doors */
        void setNumberOfDoors(int doors);
        /** Sets the fuel type */
        void setFuelType(String fuelType);
    }
    
    /**
     * Additional interface for motorcycle-specific properties.
     */
    interface MotorVehicle {
        /** @return number of wheels (usually 2) */
        int getNumberOfWheels();
        /** @return type of motorcycle (sport, cruiser, off-road) */
        String getMotorcycleType();
        /** Sets the number of wheels */
        void setNumberOfWheels(int wheels);
        /** Sets the motorcycle type */
        void setMotorcycleType(String type);
    }
    
    /**
     * Additional interface for truck-specific properties.
     */
    interface TruckVehicle {
        /** @return cargo capacity in tons */
        double getCargoCapacity();
        /** @return transmission type (manual or automatic) */
        String getTransmissionType();
        /** Sets cargo capacity in tons */
        void setCargoCapacity(double capacity);
        /** Sets transmission type */
        void setTransmissionType(String transmission);
    }
    
    // ======================== CLASS IMPLEMENTATIONS ========================
    
    /**
     * Car class implements Vehicle and CarVehicle interfaces.
     */
    static class Car implements Vehicle, CarVehicle {
        private String make;
        private String model;
        private int year;
        private int numberOfDoors;
        private String fuelType;
        
        public Car(String make, String model, int year, int numberOfDoors, String fuelType) {
            this.make = make;
            this.model = model;
            this.year = year;
            this.numberOfDoors = numberOfDoors;
            this.fuelType = fuelType;
        }
        
        @Override
        public String getMake() { return make; }
        @Override
        public String getModel() { return model; }
        @Override
        public int getYear() { return year; }
        @Override
        public int getNumberOfDoors() { return numberOfDoors; }
        @Override
        public String getFuelType() { return fuelType; }
        @Override
        public void setNumberOfDoors(int doors) { this.numberOfDoors = doors; }
        @Override
        public void setFuelType(String fuelType) { this.fuelType = fuelType; }
        
        public void displayDetails() {
            System.out.println("\n--- CAR DETAILS ---");
            System.out.println("Make: " + make);
            System.out.println("Model: " + model);
            System.out.println("Year: " + year);
            System.out.println("Doors: " + numberOfDoors);
            System.out.println("Fuel Type: " + fuelType);
        }
    }
    
    /**
     * Motorcycle class implements Vehicle and MotorVehicle interfaces.
     */
    static class Motorcycle implements Vehicle, MotorVehicle {
        private String make;
        private String model;
        private int year;
        private int numberOfWheels;
        private String motorcycleType;
        
        public Motorcycle(String make, String model, int year, int numberOfWheels, String motorcycleType) {
            this.make = make;
            this.model = model;
            this.year = year;
            this.numberOfWheels = numberOfWheels;
            this.motorcycleType = motorcycleType;
        }
        
        @Override
        public String getMake() { return make; }
        @Override
        public String getModel() { return model; }
        @Override
        public int getYear() { return year; }
        @Override
        public int getNumberOfWheels() { return numberOfWheels; }
        @Override
        public String getMotorcycleType() { return motorcycleType; }
        @Override
        public void setNumberOfWheels(int wheels) { this.numberOfWheels = wheels; }
        @Override
        public void setMotorcycleType(String type) { this.motorcycleType = type; }
        
        public void displayDetails() {
            System.out.println("\n--- MOTORCYCLE DETAILS ---");
            System.out.println("Make: " + make);
            System.out.println("Model: " + model);
            System.out.println("Year: " + year);
            System.out.println("Wheels: " + numberOfWheels);
            System.out.println("Type: " + motorcycleType);
        }
    }
    
    /**
     * Truck class implements Vehicle and TruckVehicle interfaces.
     */
    static class Truck implements Vehicle, TruckVehicle {
        private String make;
        private String model;
        private int year;
        private double cargoCapacity;
        private String transmissionType;
        
        public Truck(String make, String model, int year, double cargoCapacity, String transmissionType) {
            this.make = make;
            this.model = model;
            this.year = year;
            this.cargoCapacity = cargoCapacity;
            this.transmissionType = transmissionType;
        }
        
        @Override
        public String getMake() { return make; }
        @Override
        public String getModel() { return model; }
        @Override
        public int getYear() { return year; }
        @Override
        public double getCargoCapacity() { return cargoCapacity; }
        @Override
        public String getTransmissionType() { return transmissionType; }
        @Override
        public void setCargoCapacity(double capacity) { this.cargoCapacity = capacity; }
        @Override
        public void setTransmissionType(String transmission) { this.transmissionType = transmission; }
        
        public void displayDetails() {
            System.out.println("\n--- TRUCK DETAILS ---");
            System.out.println("Make: " + make);
            System.out.println("Model: " + model);
            System.out.println("Year: " + year);
            System.out.println("Cargo Capacity: " + cargoCapacity + " tons");
            System.out.println("Transmission: " + transmissionType);
        }
    }
    
    // ======================== MAIN PROGRAM WITH ERROR HANDLING ========================
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;
        
        System.out.println("==============================================");
        System.out.println("   VEHICLE INFORMATION SYSTEM - RENTAL AGENCY");
        System.out.println("==============================================");
        
        do {
            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Add a Car");
            System.out.println("2. Add a Motorcycle");
            System.out.println("3. Add a Truck");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            
            // Input validation for menu choice
            while (!scanner.hasNextInt()) {
                System.out.println("Error: Please enter a valid number (1-4).");
                scanner.next();
            }
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            switch (choice) {
                case 1:
                    createCar(scanner);
                    break;
                case 2:
                    createMotorcycle(scanner);
                    break;
                case 3:
                    createTruck(scanner);
                    break;
                case 4:
                    System.out.println("Exiting system. Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1, 2, 3, or 4.");
            }
        } while (choice != 4);
        
        scanner.close();
    }
    
    /**
     * Prompts user for Car details with full error handling.
     */
    private static void createCar(Scanner scanner) {
        System.out.println("\n--- ADD A NEW CAR ---");
        
        String make = getNonEmptyString(scanner, "Enter make (e.g., Toyota): ");
        String model = getNonEmptyString(scanner, "Enter model (e.g., Camry): ");
        int year = getYearInput(scanner);
        int doors = getDoorsInput(scanner);
        String fuelType = getFuelTypeInput(scanner);
        
        Car car = new Car(make, model, year, doors, fuelType);
        car.displayDetails();
        System.out.println("Car added successfully!\n");
    }
    
    /**
     * Prompts user for Motorcycle details with full error handling.
     */
    private static void createMotorcycle(Scanner scanner) {
        System.out.println("\n--- ADD A NEW MOTORCYCLE ---");
        
        String make = getNonEmptyString(scanner, "Enter make (e.g., Harley-Davidson): ");
        String model = getNonEmptyString(scanner, "Enter model (e.g., Sportster): ");
        int year = getYearInput(scanner);
        int wheels = getWheelsInput(scanner);
        String motorcycleType = getMotorcycleTypeInput(scanner);
        
        Motorcycle bike = new Motorcycle(make, model, year, wheels, motorcycleType);
        bike.displayDetails();
        System.out.println("Motorcycle added successfully!\n");
    }
    
    /**
     * Prompts user for Truck details with full error handling.
     */
    private static void createTruck(Scanner scanner) {
        System.out.println("\n--- ADD A NEW TRUCK ---");
        
        String make = getNonEmptyString(scanner, "Enter make (e.g., Volvo): ");
        String model = getNonEmptyString(scanner, "Enter model (e.g., FH16): ");
        int year = getYearInput(scanner);
        double capacity = getCargoCapacityInput(scanner);
        String transmission = getTransmissionTypeInput(scanner);
        
        Truck truck = new Truck(make, model, year, capacity, transmission);
        truck.displayDetails();
        System.out.println("Truck added successfully!\n");
    }
    
    // ---------- Helper methods with robust error handling ----------
    
    private static String getNonEmptyString(Scanner scanner, String prompt) {
        String input;
        while (true) {
            System.out.print(prompt);
            input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Error: Input cannot be empty. Please try again.");
        }
    }
    
    private static int getYearInput(Scanner scanner) {
        int year;
        while (true) {
            System.out.print("Enter year (1886-2026): ");
            if (scanner.hasNextInt()) {
                year = scanner.nextInt();
                if (year >= 1886 && year <= 2026) {
                    scanner.nextLine(); // consume newline
                    return year;
                } else {
                    System.out.println("Error: Year must be between 1886 and 2026.");
                }
            } else {
                System.out.println("Error: Please enter a valid integer for year.");
                scanner.next();
            }
        }
    }
    
    private static int getDoorsInput(Scanner scanner) {
        int doors;
        while (true) {
            System.out.print("Enter number of doors (2, 4, or 5): ");
            if (scanner.hasNextInt()) {
                doors = scanner.nextInt();
                if (doors == 2 || doors == 4 || doors == 5) {
                    scanner.nextLine();
                    return doors;
                } else {
                    System.out.println("Error: Doors must be 2, 4, or 5.");
                }
            } else {
                System.out.println("Error: Please enter a valid integer.");
                scanner.next();
            }
        }
    }
    
    private static String getFuelTypeInput(Scanner scanner) {
        String fuel;
        while (true) {
            System.out.print("Enter fuel type (petrol/diesel/electric): ");
            fuel = scanner.nextLine().trim().toLowerCase();
            if (fuel.equals("petrol") || fuel.equals("diesel") || fuel.equals("electric")) {
                return fuel;
            }
            System.out.println("Error: Fuel type must be 'petrol', 'diesel', or 'electric'.");
        }
    }
    
    private static int getWheelsInput(Scanner scanner) {
        int wheels;
        while (true) {
            System.out.print("Enter number of wheels (usually 2 or 3): ");
            if (scanner.hasNextInt()) {
                wheels = scanner.nextInt();
                if (wheels == 2 || wheels == 3) {
                    scanner.nextLine();
                    return wheels;
                } else {
                    System.out.println("Error: Wheels must be 2 or 3.");
                }
            } else {
                System.out.println("Error: Please enter a valid integer.");
                scanner.next();
            }
        }
    }
    
    private static String getMotorcycleTypeInput(Scanner scanner) {
        String type;
        while (true) {
            System.out.print("Enter motorcycle type (sport/cruiser/off-road): ");
            type = scanner.nextLine().trim().toLowerCase();
            if (type.equals("sport") || type.equals("cruiser") || type.equals("off-road")) {
                return type;
            }
            System.out.println("Error: Type must be 'sport', 'cruiser', or 'off-road'.");
        }
    }
    
    private static double getCargoCapacityInput(Scanner scanner) {
        double capacity;
        while (true) {
            System.out.print("Enter cargo capacity (tons, e.g., 5.5): ");
            if (scanner.hasNextDouble()) {
                capacity = scanner.nextDouble();
                if (capacity > 0 && capacity <= 100) {
                    scanner.nextLine();
                    return capacity;
                } else {
                    System.out.println("Error: Capacity must be between 0 and 100 tons.");
                }
            } else {
                System.out.println("Error: Please enter a valid number.");
                scanner.next();
            }
        }
    }
    
    private static String getTransmissionTypeInput(Scanner scanner) {
        String trans;
        while (true) {
            System.out.print("Enter transmission type (manual/automatic): ");
            trans = scanner.nextLine().trim().toLowerCase();
            if (trans.equals("manual") || trans.equals("automatic")) {
                return trans;
            }
            System.out.println("Error: Transmission must be 'manual' or 'automatic'.");
        }
    }
}