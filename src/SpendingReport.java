import java.text.NumberFormat;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

public class SpendingReport {
    private ArrayList<Purchase> purchases;
    private NumberFormat money = NumberFormat.getCurrencyInstance(java.util.Locale.US);

    public SpendingReport(ArrayList<Purchase> purchases) {
        this.purchases = purchases;
    }

    // TreeMap keeps keys sorted
    public Map<String, Double> totalsByStore() {
        Map<String, Double> totals = new TreeMap<>();
        for (Purchase p : purchases) {
            addToTotal(totals, p.getStore(), p.getPrice());
        }
        return totals;
    }

    public Map<String, Double> totalsByCategory() {
        Map<String, Double> totals = new TreeMap<>();
        for (Purchase p : purchases) {
            addToTotal(totals, p.getCategory(), p.getPrice());
        }
        return totals;
    }

    // YearMonth not month number so nov 2025 and nov 2026 stay separate
    public Map<YearMonth, Double> totalsByMonth() {
        Map<YearMonth, Double> totals = new TreeMap<>();
        for (Purchase p : purchases) {
            addToTotal(totals, YearMonth.from(p.getDate()), p.getPrice());
        }
        return totals;
    }

    private <K> void addToTotal(Map<K, Double> totals, K key, double amount) {
        totals.put(key, totals.getOrDefault(key, 0.0) + amount);
    }

    public double totalForMonth(YearMonth month) {
        return totalsByMonth().getOrDefault(month, 0.0);
    }

    // Map<?, Double> so one method prints store, category, and month totals
    public void printTotals(String title, Map<?, Double> totals) {
        System.out.println();
        System.out.println(title);
        if (totals.isEmpty()) {
            System.out.println("No purchases yet.");
            return;
        }
        for (Map.Entry<?, Double> entry : totals.entrySet()) {
            System.out.println("  " + entry.getKey() + ": " + money.format(entry.getValue()));
        }
    }
}
