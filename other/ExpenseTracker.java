import java.util.Scanner;

class Expense {
    double amount;
    String category;
    String description;
    
    Expense(double amount, String category, String description) {
        this.amount = amount;
        this.category = category;
        this.description = description;
    }
    
    @Override
    public String toString() {
        return "Amount: $" + amount + ", Category: " + category + ", Description: " + description;
    }
}

public class ExpenseTracker {
    static Expense[] expenses = new Expense[100]; // Array to store expenses
    static int count = 0; // Track number of expenses
    
    // Add an expense
    static void addExpense(double amount, String category, String description) {
        if (count < expenses.length) {
            expenses[count] = new Expense(amount, category, description);
            count++;
            System.out.println("Expense added successfully!");
        } else {
            System.out.println("Storage full!");
        }
    }
    
    // View all expenses
    static void viewExpenses() {
        if (count == 0) {
            System.out.println("No expenses recorded!");
            return;
        }
        System.out.println("All Expenses:");
        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + expenses[i]);
        }
    }
    
    // Calculate total spending
    static double getTotalSpending() {
        double total = 0;
        for (int i = 0; i < count; i++) {
            total += expenses[i].amount;
        }
        return total;
    }
    
    // Category-wise summary
    static void categorySummary() {
        if (count == 0) {
            System.out.println("No expenses to summarize!");
            return;
        }
        // Simple approach: Check for common categories
        double foodTotal = 0, travelTotal = 0, otherTotal = 0;
        for (int i = 0; i < count; i++) {
            if (expenses[i].category.equalsIgnoreCase("Food")) {
                foodTotal += expenses[i].amount;
            } else if (expenses[i].category.equalsIgnoreCase("Travel")) {
                travelTotal += expenses[i].amount;
            } else {
                otherTotal += expenses[i].amount;
            }
        }
        System.out.println("Category Summary:");
        System.out.println("Food: $" + foodTotal);
        System.out.println("Travel: $" + travelTotal);
        System.out.println("Other: $" + otherTotal);
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\nExpense Tracker Menu:");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Category Summary");
            System.out.println("4. Total Spending");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Clear buffer
            
            if (choice == 1) {
                System.out.print("Enter amount: ");
                double amount = scanner.nextDouble();
                scanner.nextLine();
                System.out.print("Enter category (e.g., Food, Travel): ");
                String category = scanner.nextLine();
                System.out.print("Enter description: ");
                String description = scanner.nextLine();
                addExpense(amount, category, description);
            } else if (choice == 2) {
                viewExpenses();
            } else if (choice == 3) {
                categorySummary();
            } else if (choice == 4) {
                System.out.println("Total Spending: $" + getTotalSpending());
            } else if (choice == 5) {
                System.out.println("Goodbye!");
                break;
            } else {
                System.out.println("Invalid option!");
            }
        }
        scanner.close();
    }
}