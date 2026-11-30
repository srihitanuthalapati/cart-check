import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.time.YearMonth;
import java.util.Scanner;


public class Main {
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        PurchaseStore store = new PurchaseStore("data/purchases.csv");
        store.load();
        Budget budget = new Budget("data/budget.txt");
        budget.load();

        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("=== Cart Check ===");
            System.out.println("1. Add a purchase");
            System.out.println("2. View spending by store");
            System.out.println("3. View spending by category");
            System.out.println("4. View spending by month");
            System.out.println("5. Set monthly budget");
            System.out.println("6. View category chart");
            System.out.println("7. Quit");
            System.out.print("> ");

            if (!input.hasNextLine()) {
                break; // exit instead of crash
            }
            String choice = input.nextLine().trim();
            SpendingReport report = new SpendingReport(store.getPurchases());

            switch (choice) {
                case "1":
                    addPurchase(store);
                    break;
                case "2":
                    report.printTotals("Spending by store", report.totalsByStore());
                    break;
                case "3":
                    report.printTotals("Spending by category", report.totalsByCategory());
                    break;
                case "4":
                    report.printTotals("Spending by month", report.totalsByMonth());
                    System.out.println();
                    System.out.println("This month: " + budget.check(report.totalForMonth(YearMonth.now())));
                    break;
                case "5":
                    double limit = askPrice("Monthly budget: $");
                    budget.setLimit(limit);
                    System.out.println("Budget saved.");
                    break;
                case "6":
                    report.printCategoryChart();
                    break;
                case "7":
                    running = false;
                    break;
                default:
                    System.out.println("Please enter a number from 1 to 7.");
            }
        }
        System.out.println("Bye!");
    }

    private static void addPurchase(PurchaseStore store) {
        LocalDate date = askDate("Date (YYYY-MM-DD, or press Enter for today): ");
        String storeName = askText("Store: ");
        String item = askText("Item: ");
        // lowercase so "Shoes" and "shoes" count as one category
        String category = askText("Category (like tops, shoes, jeans): ").toLowerCase();
        double price = askPrice("Price: $");

        store.add(new Purchase(date, storeName, item, category, price));
        System.out.println("Saved " + item + " from " + storeName + ".");
    }

    // ask methods loop until valid so a typo only redoes one field
    private static String askText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = input.nextLine().trim();
            if (text.isEmpty()) {
                System.out.println("This can't be empty.");
            } else {
                return text;
            }
        }
    }

    private static double askPrice(String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = input.nextLine().trim().replace("$", ""); // allow typing numbers like $24.99
            try {
                double price = Double.parseDouble(text);
                if (price > 0) {
                    return Math.round(price * 100) / 100.0; // round to cents
                }
                System.out.println("Price has to be more than 0.");
            } catch (NumberFormatException e) {
                System.out.println("That's not a number. Try something like 24.99");
            }
        }
    }

    // enter = today, most purchases get logged same day
    private static LocalDate askDate(String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = input.nextLine().trim();
            if (text.isEmpty()) {
                return LocalDate.now();
            }
            try {
                return LocalDate.parse(text);
            } catch (DateTimeParseException e) {
                System.out.println("Use the format YYYY-MM-DD, like 2026-11-28.");
            }
        }
    }
}
