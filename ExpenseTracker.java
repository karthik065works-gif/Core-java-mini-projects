package MiniProjects;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class ExpenseTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of days to track Budget");
        int dayNumber = sc.nextInt();
        System.out.println("Enter your Daily target spend Amounts:");
        int dailyTargetLimit = sc.nextInt();
        List<Double>ExpensePurse = new ArrayList<>();
        for(int i = 0 ; i < dayNumber;i++){
            System.out.println("Enter the Days Expense");
            double dailyExpenses = sc.nextDouble();
            ExpensePurse.add(dailyExpenses);

        }
        double totalMonthExpenditure = 0.0;
        int excessBudgetDays = 0;
        //total monthly expenditure calculation
        for(Double expense:ExpensePurse){
            totalMonthExpenditure += expense;
        }
        //Exceeding budget days calculation
        int countDaysExceeded = 0;
        int daycount = 1;
        for(double expenses: ExpensePurse){
            if(expenses > dailyTargetLimit){
                System.out.println("Exceeded budget limit on day:" + daycount);
                countDaysExceeded += 1;
                daycount += 1;
            }
        }
        System.out.println("Days overbudget happened:" + countDaysExceeded);
        System.out.println("Enter the number of Days in the month");
        int n = sc.nextInt();
        double monthlyBudget = n*dailyTargetLimit;
        System.out.println("The monthly safe spend budgets set by you " + monthlyBudget  );
        System.out.println("Your monthly spending here is:" + totalMonthExpenditure);
        if(totalMonthExpenditure > monthlyBudget){
            System.out.println("Overspending do Expense Audit");
        }
        if(totalMonthExpenditure <= monthlyBudget){
            System.out.println("No overspending safe under limits");
        }
        if(totalMonthExpenditure < monthlyBudget){
            System.out.println("Under spending well under limits");
        }



    }
}
