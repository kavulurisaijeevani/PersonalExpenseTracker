import java.util.ArrayList;
import java.util.Scanner;

class Transaction {
    double amount;
    String type;   // Income or Expense
    String category;

    Transaction(double amount, String type, String category) {
        this.amount = amount;
        this.type = type;
        this.category = category;
    }
}

public class ExpenseTracker {

    static ArrayList<Transaction> transactions = new ArrayList<>();

    public static void addIncome(Scanner sc) {
        System.out.print("Enter income amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();  

        System.out.print("Enter income source: ");
        String source = sc.nextLine();

        transactions.add(new Transaction(amount, "Income", source));
        System.out.println("Income added successfully!\n");
    }

    public static void addExpense(Scanner sc) {
        System.out.print("Enter expense amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();

        System.out.print("Enter expense category: ");
        String category = sc.nextLine();

        transactions.add(new Transaction(amount, "Expense", category));
        System.out.println("Expense added successfully!\n");
    }

    public static void viewReport() {
        double totalIncome = 0;
        double totalExpense = 0;

        for (Transaction t : transactions) {
            if (t.type.equals("Income")) {
                totalIncome += t.amount;
            } else {
                totalExpense += t.amount;
            }
        }

        double balance = totalIncome - totalExpense;

        System.out.println("\n------ Report ------");
        System.out.println("Total Income: " + totalIncome);
        System.out.println("Total Expense: " + totalExpense);
        System.out.println("Remaining Balance: " + balance);
        System.out.println("--------------------\n");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("===== Personal Expense Tracker =====");
            System.out.println("1. Add Income");
            System.out.println("2. Add Expense");
            System.out.println("3. View Report");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addIncome(sc);
                    break;
                case 2:
                    addExpense(sc);
                    break;
                case 3:
                    viewReport();
                    break;
                case 4:
                    System.out.println("Thank you for using Expense Tracker!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}