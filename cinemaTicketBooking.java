package MiniProjects;

import java.util.Arrays;
import java.util.Scanner;

public class CinemaHallSeatManager {

    private static final int ROWS = 6;
    private static final int COLS = 8;
    private static final int SILVER_PRICE = 180;   // Rows A-B
    private static final int GOLD_PRICE = 250;     // Rows C-D
    private static final int PLATINUM_PRICE = 350; // Rows E-F

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[][] cinemaHall = new char[ROWS][COLS];

        // 1. Initialize all seats to 'O' (Open)
        for (char[] row : cinemaHall) {
            Arrays.fill(row, 'O');
        }

        int totalRevenue = 0;
        int bookedCount = 0;
        boolean running = true;

        System.out.println("==========================================");
        System.out.println("    Welcome to La Maris Ticket Booking    ");
        System.out.println("==========================================");

        while (running) {
            printMenu();
            String menuChoice = sc.nextLine().trim();

            switch (menuChoice) {
                case "1":
                    displaySeatingChart(cinemaHall);
                    break;

                case "2":
                    displaySeatingChart(cinemaHall);
                    System.out.print("Enter seat(s) to book separated by spaces (e.g., C4 C5 E1): ");
                    String[] seatsToBook = sc.nextLine().trim().toUpperCase().split("\\s+");

                    int currentBookingTotal = 0;
                    int newlyBooked = 0;

                    for (String seat : seatsToBook) {
                        int[] coords = parseSeat(seat);
                        if (coords == null) {
                            System.out.println("[Invalid] '" + seat + "' is out of bounds. Use A1–F8.");
                            continue;
                        }

                        int r = coords[0];
                        int c = coords[1];

                        if (cinemaHall[r][c] == 'X') {
                            System.out.println("[Unavailable] Seat " + seat + " is already booked ('X').");
                        } else {
                            cinemaHall[r][c] = 'X';
                            int price = getSeatPrice(r);
                            currentBookingTotal += price;
                            totalRevenue += price;
                            bookedCount++;
                            newlyBooked++;
                            System.out.println("[Booked] Seat " + seat + " (₹" + price + ")");
                        }
                    }

                    if (newlyBooked > 0) {
                        System.out.println("------------------------------------------");
                        System.out.println("Tickets Booked: " + newlyBooked + " | Ticket Total: ₹" + currentBookingTotal);
                        System.out.println("------------------------------------------");
                    }
                    break;

                case "3":
                    displaySeatingChart(cinemaHall);
                    System.out.print("Enter seat to cancel (e.g., C4): ");
                    String seatToCancel = sc.nextLine().trim().toUpperCase();
                    int[] coords = parseSeat(seatToCancel);

                    if (coords == null) {
                        System.out.println("[Invalid] '" + seatToCancel + "' is out of bounds. Use A1–F8.");
                    } else if (cinemaHall[coords[0]][coords[1]] == 'O') {
                        System.out.println("[Error] Seat " + seatToCancel + " is not currently booked.");
                    } else {
                        cinemaHall[coords[0]][coords[1]] = 'O';
                        int refund = getSeatPrice(coords[0]);
                        totalRevenue -= refund;
                        bookedCount--;
                        System.out.println("[Cancelled] Booking for " + seatToCancel + " cancelled. Refunded: ₹" + refund);
                    }
                    break;

                case "4":
                    int totalSeats = ROWS * COLS;
                    double occupancy = ((double) bookedCount / totalSeats) * 100;
                    System.out.println("\n========= Multiplex Analytics =========");
                    System.out.printf("Seats Occupied : %d / %d (%.2f%%)%n", bookedCount, totalSeats, occupancy);
                    System.out.println("Total Revenue  : ₹" + totalRevenue);
                    System.out.println("=======================================\n");
                    break;

                case "5":
                    System.out.println("Thank you for using La Maris Ticket Booking. Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("[Error] Invalid option. Please select 1–5.");
            }
        }
        sc.close();
    }

    private static void printMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. View Seating Chart");
        System.out.println("2. Book Seats");
        System.out.println("3. Cancel Booking");
        System.out.println("4. View Occupancy & Revenue");
        System.out.println("5. Exit");
        System.out.print("Select an option: ");
    }

    private static void displaySeatingChart(char[][] hall) {
        System.out.println("\n=========== SCREEN THIS WAY ===========");
        System.out.print("    ");
        for (int col = 1; col <= COLS; col++) {
            System.out.print(col + "  ");
        }
        System.out.println("\n  ------------------------------------");

        for (int i = 0; i < ROWS; i++) {
            char rowLabel = (char) ('A' + i);
            String tierTag = (i < 2) ? "[Silver   ₹180]" : (i < 4) ? "[Gold     ₹250]" : "[Platinum ₹350]";

            System.out.print(rowLabel + " | ");
            for (int j = 0; j < COLS; j++) {
                System.out.print(hall[i][j] + "  ");
            }
            System.out.println(" " + tierTag);
        }
        System.out.println("========================================");
        System.out.println("Legend: O = Open | X = Booked\n");
    }

    private static int getSeatPrice(int rowIndex) {
        if (rowIndex <= 1) return SILVER_PRICE; // Rows A, B
        if (rowIndex <= 3) return GOLD_PRICE;   // Rows C, D
        return PLATINUM_PRICE;                  // Rows E, F
    }

    // Converts "C4" ->. Returns null if invalid format or out of bounds.
    private static int[] parseSeat(String seat) {
        if (seat.length() < 2 || seat.length() > 3) {
            return null;
        }
        char rowChar = seat.charAt(0);
        if (rowChar < 'A' || rowChar >= ('A' + ROWS)) {
            return null;
        }
        try {
            int colNum = Integer.parseInt(seat.substring(1));
            if (colNum < 1 || colNum > COLS) {
                return null;
            }
            return new int[]{rowChar - 'A', colNum - 1};
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
