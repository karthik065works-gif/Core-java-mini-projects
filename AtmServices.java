
package MiniProjects;

import java.util.HashMap;
import java.util.Scanner;

public class AtmServices {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Account configuration
        int atmPin = 1234;
        double initialBalance = 15000.00;
        int attempts = 1;

        // Session transaction tracking
        double totalDeposited = 0;
        double totalWithdrawn = 0;

        HashMap<String, Double> logs = new HashMap<>();

        // Authentication logic - maximum three attempts
        boolean authenticated = false;

        while (attempts <= 3) {

            System.out.println("\nPlease Enter your ATM PIN:");

            int userInput = sc.nextInt();

            if (userInput == atmPin) {

                authenticated = true;
                System.out.println("User authenticated successfully!");

                break;

            } else {

                System.out.println("Incorrect PIN!");
                attempts++;

                if (attempts <= 3) {
                    System.out.println("Attempts remaining: " + (4 - attempts));
                }
            }
        }

        // Account locking procedure
        if (!authenticated) {

            System.out.println("Maximum authentication attempts exceeded.");
            System.out.println("Account locked. Access denied.");

            sc.close();
            return;
        }

        // ATM Services Menu
        int userChoice;

        do {

            System.out.println("\n========== ATM SERVICES ==========");
            System.out.println("1> Display Balance");
            System.out.println("2> Withdrawal Funds");
            System.out.println("3> Deposit Funds");
            System.out.println("4> Mini-Statement");
            System.out.println("5> Exit from Services");

            System.out.println("Enter the service you want to choose:");

            userChoice = sc.nextInt();

            // Display balance functionality
            if (userChoice == 1) {

                System.out.println("Displaying Account Balance");
                System.out.printf("Available funds: Rs. %.2f%n", initialBalance);

                logs.put("Balance Inquiry", initialBalance);
            }

            // Withdrawal functionality
            if (userChoice == 2) {

                System.out.println("Enter the funds to be withdrawn:");

                double withdrawals = sc.nextDouble();

                if (withdrawals <= 0) {

                    System.out.println("Withdrawal amount must be greater than zero.");

                } else if (withdrawals > 20000) {

                    System.out.println("Maximum withdrawal limit is Rs. 20,000 per transaction.");

                } else if (withdrawals % 100 != 0) {

                    System.out.println("Withdrawal must be in multiples of Rs. 100.");

                } else if (initialBalance - withdrawals < 1000) {

                    System.out.println("Insufficient funds or minimum balance requirement violated.");

                } else {

                    initialBalance -= withdrawals;
                    totalWithdrawn += withdrawals;

                    logs.put("Withdrawal", withdrawals);

                    System.out.println("Withdrawal successful!");
                    System.out.printf("Available balance: Rs. %.2f%n", initialBalance);
                }
            }

            // Deposit functionality
            if (userChoice == 3) {

                System.out.println("Enter the amount to be deposited:");

                double deposits = sc.nextDouble();

                if (deposits <= 0) {

                    System.out.println("Deposit amount must be greater than zero.");

                } else if (deposits > 50000) {

                    System.out.println("Maximum deposit limit is Rs. 50,000 per transaction.");

                } else {

                    initialBalance += deposits;
                    totalDeposited += deposits;

                    logs.put("Deposit", deposits);

                    System.out.println("Deposit successful!");
                    System.out.printf("Available funds: Rs. %.2f%n", initialBalance);
                }
            }

            // Mini statement functionality
            if (userChoice == 4) {

                System.out.println("\n========== MINI STATEMENT ==========");

                System.out.printf("Opening Balance: Rs. %.2f%n", 15000.00);
                System.out.printf("Total Deposited: Rs. %.2f%n", totalDeposited);
                System.out.printf("Total Withdrawn: Rs. %.2f%n", totalWithdrawn);
                System.out.printf("Current Balance: Rs. %.2f%n", initialBalance);

                System.out.println("\nTransaction Logs:");
                System.out.println(logs);

                System.out.println("====================================");
            }

            // Exit functionality
            if (userChoice == 5) {

                System.out.println("Exiting ATM Services...");
                System.out.println("Thank you for using our ATM!");

            }

            // Invalid menu selection
            if (userChoice < 1 || userChoice > 5) {

                System.out.println("Invalid service selection. Please try again.");

            }

        } while (userChoice != 5);

        sc.close();
    }
}
