
package MiniProjects;

import java.util.Scanner;

public class ElectricityBillEstimator {

    public static void main(String[] args) {

        // Input and welcome screen
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Electricity Bill Estimation Center");

        System.out.println("Enter the customer Name:");
        String customerName = sc.nextLine();

        System.out.println("Enter the connection type (Domestic/Commercial):");
        String connectionType = sc.nextLine();

        System.out.println("Enter the units consumed:");
        double unitConsumed = sc.nextDouble();

        // Input validation
        if (unitConsumed < 0) {
            System.out.println("Invalid units. Please enter proper units.");
            sc.close();
            return;
        }

        // Connection type validation
        if (!connectionType.equalsIgnoreCase("Domestic")
                && !connectionType.equalsIgnoreCase("Commercial")) {
            System.out.println("Invalid connection type.");
            sc.close();
            return;
        }

        // Bill calculation variables
        double electricityDuty = 0.05 * unitConsumed;
        double finalPayable = 0;

        double meterRentDomestic = 100.00;
        double meterRentCommercial = 250.00;

        double meterRent;

        if (connectionType.equalsIgnoreCase("Domestic")) {
            meterRent = meterRentDomestic;

            if (unitConsumed <= 100) {
                finalPayable = (4.50 * unitConsumed)
                        + electricityDuty + meterRent;

            } else if (unitConsumed <= 200) {
                finalPayable = (4.50 * 100)
                        + (6.50 * (unitConsumed - 100))
                        + electricityDuty + meterRent;

            } else if (unitConsumed <= 500) {
                finalPayable = (4.50 * 100)
                        + (6.50 * 100)
                        + (8.00 * (unitConsumed - 200))
                        + electricityDuty + meterRent;

            } else {
                finalPayable = (4.50 * 100)
                        + (6.50 * 100)
                        + (8.00 * (unitConsumed - 200))
                        + electricityDuty + meterRent;
            }

        } else {

            meterRent = meterRentCommercial;

            if (unitConsumed <= 300) {
                finalPayable = (9.50 * unitConsumed)
                        + electricityDuty + meterRent;

            } else {
                finalPayable = (9.50 * 300)
                        + (11.00 * (unitConsumed - 300))
                        + electricityDuty + meterRent;
            }
        }

        // Bill printer
        System.out.println("\n========== ELECTRICITY BILL ==========");
        System.out.println("Customer Name: " + customerName);
        System.out.println("Connection Type: " + connectionType);
        System.out.println("Units Consumed: " + unitConsumed);
        System.out.println("Meter Rent: " + meterRent);
        System.out.println("Electricity Duty: " + electricityDuty);
        System.out.printf("Final Payable: Rs. %.2f%n", finalPayable);
        System.out.println("======================================");

        sc.close();
    }
}
