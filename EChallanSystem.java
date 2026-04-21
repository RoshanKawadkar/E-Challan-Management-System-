
import java.util.*;

// Base Class
class Person {

    String name;
    String licenseNo;

    void getPersonDetails(Scanner sc) {
        System.out.print("Enter Name: ");
        name = sc.nextLine();

        System.out.print("Enter License Number: ");
        licenseNo = sc.nextLine();
    }

    void displayPerson() {
        System.out.println("Name: " + name);
        System.out.println("License No: " + licenseNo);
    }
}

// Derived Class
class Vehicle extends Person {

    String vehicleNo;
    String vehicleType;

    void getVehicleDetails(Scanner sc) {
        System.out.print("Enter Vehicle Number: ");
        vehicleNo = sc.nextLine();

        System.out.print("Enter Vehicle Type: ");
        vehicleType = sc.nextLine();
    }

    void displayVehicle() {
        System.out.println("Vehicle No: " + vehicleNo);
        System.out.println("Vehicle Type: " + vehicleType);
    }
}

// Multilevel Derived Class
class Challan extends Vehicle {

    int challanNo;
    String offense;
    double fineAmount;
    String paymentStatus = "Unpaid";

    void createChallan(Scanner sc) {
        System.out.print("Enter Challan Number: ");
        challanNo = sc.nextInt();
        sc.nextLine();

        getPersonDetails(sc);
        getVehicleDetails(sc);

        System.out.print("Enter Offense: ");
        offense = sc.nextLine();

        System.out.print("Enter Fine Amount: ");
        fineAmount = sc.nextDouble();
        sc.nextLine();

        paymentStatus = "Unpaid";
    }

    void payChallan() {
        paymentStatus = "Paid";
        System.out.println("Payment Successful!");
    }

    void displayChallan() {
        System.out.println("\n--- Challan Details ---");
        System.out.println("Challan No: " + challanNo);
        displayPerson();
        displayVehicle();
        System.out.println("Offense: " + offense);
        System.out.println("Fine Amount: ₹" + fineAmount);
        System.out.println("Payment Status: " + paymentStatus);
    }
}

// Main Class
public class EChallanSystem {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Challan> list = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== E-Challan Management System =====");
            System.out.println("1. Create Challan");
            System.out.println("2. Display All Challans");
            System.out.println("3. Search Challan");
            System.out.println("4. Update Challan");
            System.out.println("5. Delete Challan");
            System.out.println("6. Pay Challan");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    Challan c = new Challan();
                    c.createChallan(sc);
                    list.add(c);
                    System.out.println("Challan Added Successfully!");
                    break;

                case 2:
                    if (list.isEmpty()) {
                        System.out.println("No challans found!");
                    } else {
                        for (Challan ch : list) {
                            ch.displayChallan();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Challan Number to Search: ");
                    int searchNo = sc.nextInt();
                    boolean found = false;

                    for (Challan ch : list) {
                        if (ch.challanNo == searchNo) {
                            ch.displayChallan();
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Challan not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Challan Number to Update: ");
                    int updateNo = sc.nextInt();
                    sc.nextLine();
                    boolean updated = false;

                    for (Challan ch : list) {
                        if (ch.challanNo == updateNo) {
                            System.out.println("Enter New Details:");
                            ch.createChallan(sc);
                            updated = true;
                            break;
                        }
                    }

                    if (!updated) {
                        System.out.println("Challan not found!");
                    }
                    break;

                case 5:
                    System.out.print("Enter Challan Number to Delete: ");
                    int deleteNo = sc.nextInt();
                    boolean deleted = false;

                    Iterator<Challan> it = list.iterator();

                    while (it.hasNext()) {
                        Challan ch = it.next();
                        if (ch.challanNo == deleteNo) {
                            it.remove();
                            deleted = true;
                            break;
                        }
                    }

                    if (deleted) {
                        System.out.println("Challan Deleted Successfully!");
                    } else {
                        System.out.println("Challan not found!");
                    }
                    break;

                case 6:
                    boolean hasUnpaid = false;

                    System.out.println("\n--- Unpaid Challans ---");

                    for (Challan ch : list) {
                        if (ch.paymentStatus.equals("Unpaid")) {
                            System.out.println("Challan No: " + ch.challanNo
                                    + " | Name: " + ch.name
                                    + " | Fine: ₹" + ch.fineAmount);
                            hasUnpaid = true;
                        }
                    }

                    if (!hasUnpaid) {
                        System.out.println("No unpaid challans available!");
                        break;
                    }

                    System.out.print("\nEnter Challan Number to Pay: ");
                    int payNo = sc.nextInt();
                    boolean paid = false;

                    for (Challan ch : list) {
                        if (ch.challanNo == payNo && ch.paymentStatus.equals("Unpaid")) {
                            ch.payChallan();
                            paid = true;
                            break;
                        }
                    }

                    if (!paid) {
                        System.out.println("Invalid or already paid challan!");
                    }
                    break;

                case 7:
                    System.out.println("Exiting system...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}
