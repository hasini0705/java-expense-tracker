import java.util.*;
import java.io.*;

class Expense {
    String category;
    double amount;

    Expense(String category, double amount) {
        this.category = category;
        this.amount = amount;
    }
}

public class Main {

    static ArrayList<Expense> expenses = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        loadFromFile();

        int choice;

        do {
            System.out.println("\n--- Expense Tracker ---");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Total Expense");
            System.out.println("4. Save to File");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {

                case 1:
                    addExpense();
                    break;

                case 2:
                    viewExpenses();
                    break;

                case 3:
                    totalExpense();
                    break;

                case 4:
                    saveToFile();
                    break;

                case 5:
                    saveToFile();
                    System.out.println("Data saved. Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while(choice != 5);
    }

    static void addExpense() {
        System.out.print("Enter category: ");
        String category = sc.nextLine();

        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();

        expenses.add(new Expense(category, amount));

        System.out.println("Expense added.");
    }

    static void viewExpenses() {

        if(expenses.isEmpty()) {
            System.out.println("No expenses recorded.");
            return;
        }

        for(Expense e : expenses) {
            System.out.println(e.category + " - " + e.amount);
        }
    }

    static void totalExpense() {

        double total = 0;

        for(Expense e : expenses) {
            total += e.amount;
        }

        System.out.println("Total Expense: " + total);
    }

    static void saveToFile() {

        try {
            PrintWriter pw = new PrintWriter("expenses.txt");

            for(Expense e : expenses) {
                pw.println(e.category + "," + e.amount);
            }

            pw.close();
        }
        catch(Exception e) {
            System.out.println("Error saving file");
        }
    }

    static void loadFromFile() {

        try {
            File file = new File("expenses.txt");

            if(!file.exists()) return;

            Scanner fileScanner = new Scanner(file);

            while(fileScanner.hasNextLine()) {

                String line = fileScanner.nextLine();
                String[] data = line.split(",");

                String category = data[0];
                double amount = Double.parseDouble(data[1]);

                expenses.add(new Expense(category, amount));
            }

            fileScanner.close();
        }
        catch(Exception e) {
            System.out.println("Error loading file");
        }
    }
}