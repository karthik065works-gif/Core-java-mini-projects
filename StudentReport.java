package MiniProjects;

import java.util.Scanner;

public class StudentGradeManager {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of students in the class: ");
        int n = sc.nextInt();

        // Parallel arrays to store synchronized student records
        String[] names = new String[n];
        int[] mathMarks = new int[n];
        int[] physicsMarks = new int[n];
        int[] csMarks = new int[n];
        int[] totals = new int[n];
        double[] percentages = new double[n];
        String[] grades = new String[n];

        // 1. Input & Computation
        for (int i = 0; i < n; i++) {
            sc.nextLine(); // Clear leftover newline from previous nextInt()
            System.out.println("\n--- Enter details for Student " + (i + 1) + " ---");

            System.out.print("Name: ");
            names[i] = sc.nextLine();

            mathMarks[i] = readValidMark(sc, "Math");
            physicsMarks[i] = readValidMark(sc, "Physics");
            csMarks[i] = readValidMark(sc, "Computer Science");

            // Static method calls for processing
            totals[i] = calculateTotal(mathMarks[i], physicsMarks[i], csMarks[i]);
            percentages[i] = (totals[i] / 300.0) * 100.0;
            grades[i] = assignGrade(mathMarks[i], physicsMarks[i], csMarks[i], percentages[i]);
        }

        // 2. Sort all parallel arrays by total marks (descending)
        sortByRank(names, mathMarks, physicsMarks, csMarks, totals, percentages, grades);

        // 3. Output Ranked Merit Table
        printMeritTable(names, mathMarks, physicsMarks, csMarks, totals, percentages, grades);

        // 4. Output Subject Averages & Toppers
        System.out.println("\n================ SUBJECT SUMMARY ================");
        printSubjectStats("Mathematics", names, mathMarks);
        printSubjectStats("Physics", names, physicsMarks);
        printSubjectStats("Computer Science", names, csMarks);

        sc.close();
    }

    // Helper to validate marks are between 0 and 100
    public static int readValidMark(Scanner sc, String subject) {
        int mark;
        while (true) {
            System.out.print(subject + " Marks (0-100): ");
            mark = sc.nextInt();
            if (mark >= 0 && mark <= 100) {
                return mark;
            }
            System.out.println("Invalid input! Please enter a value between 0 and 100.");
        }
    }

    // Dedicated Static Method 1: Calculate Total
    public static int calculateTotal(int math, int physics, int cs) {
        return math + physics + cs;
    }

    // Dedicated Static Method 2: Assign Grade
    public static String assignGrade(int math, int physics, int cs, double percentage) {
        // Automatic 'F' if any single subject is below 35
        if (math < 35 || physics < 35 || cs < 35) {
            return "F";
        }
        if (percentage >= 90) return "A+";
        if (percentage >= 80) return "A";
        if (percentage >= 70) return "B";
        if (percentage >= 60) return "C";
        return "F";
    }

    // Dedicated Static Method 3: Sort all parallel arrays synchronously (Bubble Sort)
    public static void sortByRank(String[] names, int[] math, int[] physics, int[] cs,
                                  int[] totals, double[] percentages, String[] grades) {
        int n = totals.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (totals[j] < totals[j + 1]) {
                    // Swap totals
                    int tempTotal = totals[j];
                    totals[j] = totals[j + 1];
                    totals[j + 1] = tempTotal;

                    // Swap percentages
                    double tempPct = percentages[j];
                    percentages[j] = percentages[j + 1];
                    percentages[j + 1] = tempPct;

                    // Swap names
                    String tempName = names[j];
                    names[j] = names[j + 1];
                    names[j + 1] = tempName;

                    // Swap grades
                    String tempGrade = grades[j];
                    grades[j] = grades[j + 1];
                    grades[j + 1] = tempGrade;

                    // Swap subject marks
                    swapInt(math, j, j + 1);
                    swapInt(physics, j, j + 1);
                    swapInt(cs, j, j + 1);
                }
            }
        }
    }

    private static void swapInt(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // Dedicated Static Method 4: Find Subject Topper (handles ties)
    public static String findSubjectTopper(String[] names, int[] subjectMarks) {
        if (names.length == 0) return "N/A";

        int maxMark = subjectMarks[0];
        for (int mark : subjectMarks) {
            if (mark > maxMark) {
                maxMark = mark;
            }
        }

        StringBuilder toppers = new StringBuilder();
        for (int i = 0; i < subjectMarks.length; i++) {
            if (subjectMarks[i] == maxMark) {
                if (toppers.length() > 0) toppers.append(", ");
                toppers.append(names[i]);
            }
        }
        return toppers.toString() + " (" + maxMark + ")";
    }

    // Helper to compute subject average and print topper
    public static void printSubjectStats(String subjectName, String[] names, int[] subjectMarks) {
        int sum = 0;
        for (int mark : subjectMarks) {
            sum += mark;
        }
        double avg = (double) sum / subjectMarks.length;
        String topper = findSubjectTopper(names, subjectMarks);

        System.out.printf("%-18s | Class Avg: %6.2f | Topper: %s%n", subjectName, avg, topper);
    }

    // Print formatted merit table
    public static void printMeritTable(String[] names, int[] math, int[] physics, int[] cs,
                                       int[] totals, double[] percentages, String[] grades) {
        System.out.println("\n========================= RANKED MERIT TABLE =========================");
        System.out.printf("%-5s %-18s %-6s %-8s %-6s %-7s %-8s %-5s%n",
                "Rank", "Name", "Math", "Physics", "CS", "Total", "Pct(%)", "Grade");
        System.out.println("----------------------------------------------------------------------");

        for (int i = 0; i < names.length; i++) {
            System.out.printf("%-5d %-18s %-6d %-8d %-6d %-7d %-8.2f %-5s%n",
                    (i + 1), names[i], math[i], physics[i], cs[i], totals[i], percentages[i], grades[i]);
        }
    }
}
