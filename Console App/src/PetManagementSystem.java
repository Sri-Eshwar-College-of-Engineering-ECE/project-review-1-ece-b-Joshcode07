import java.util.ArrayList;
import java.util.Scanner;

class Customer {
    int customerId;
    String name;
    String contact;
    ArrayList<Pet> pets;

    Customer(int customerId, String name, String contact) {
        this.customerId = customerId;
        this.name = name;
        this.contact = contact;
        this.pets = new ArrayList<>();
    }
}

class Pet {
    int petId;
    String name;
    String breed;
    int age;

    Pet(int petId, String name, String breed, int age) {
        this.petId = petId;
        this.name = name;
        this.breed = breed;
        this.age = age;
    }
}

class Appointment {
    int appointmentId;
    Pet pet;
    String service;
    String date;

    Appointment(int appointmentId, Pet pet, String service, String date) {
        this.appointmentId = appointmentId;
        this.pet = pet;
        this.service = service;
        this.date = date;
    }
}

class Boarding {
    int bookingId;
    Pet pet;
    String startDate;
    String endDate;

    Boarding(int bookingId, Pet pet, String startDate, String endDate) {
        this.bookingId = bookingId;
        this.pet = pet;
        this.startDate = startDate;
        this.endDate = endDate;
    }
}
public class PetManagementSystem {
    static ArrayList<Customer> customers = new ArrayList<>();
    static ArrayList<Appointment> appointments = new ArrayList<>();
    static ArrayList<Boarding> boardings = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n--- Pet Grooming & Boarding System ---");
            System.out.println("1. Add Customer");
            System.out.println("2. Add Pet");
            System.out.println("3. Book Grooming Appointment");
            System.out.println("4. Book Boarding");
            System.out.println("5. View Customers & Pets");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1: addCustomer(); break;
                case 2: addPet(); break;
                case 3: bookGrooming(); break;
                case 4: bookBoarding(); break;
                case 5: viewCustomersPets(); break;
                case 6: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 6);
    }

    static void addCustomer() {
        System.out.print("Enter Customer ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Contact: ");
        String contact = sc.nextLine();
        customers.add(new Customer(id, name, contact));
        System.out.println("Customer added successfully!");
    }

    static void addPet() {
        if(customers.isEmpty()) {
            System.out.println("No customers found. Add a customer first!");
            return;
        }
        System.out.print("Enter Customer ID: ");
        int custId = sc.nextInt();
        sc.nextLine();
        Customer customer = null;
        for(Customer c : customers) {
            if(c.customerId == custId) {
                customer = c;
                break;
            }
        }
        if(customer == null) {
            System.out.println("Customer not found!");
            return;
        }
        System.out.print("Enter Pet ID: ");
        int petId = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Pet Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Breed: ");
        String breed = sc.nextLine();
        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        customer.pets.add(new Pet(petId, name, breed, age));
        System.out.println("Pet added successfully!");
    }

    static void bookGrooming() {
        System.out.println("Booking grooming - (Feature to be implemented)");
    }

    static void bookBoarding() {
        System.out.println("Booking boarding - (Feature to be implemented)");
    }

    static void viewCustomersPets() {
        for(Customer c : customers) {
            System.out.println("Customer ID: " + c.customerId + ", Name: " + c.name);
            for(Pet p : c.pets) {
                System.out.println("\tPet ID: " + p.petId + ", Name: " + p.name + ", Breed: " + p.breed + ", Age: " + p.age);
            }
        }
    }
}
