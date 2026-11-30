import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.text.NumberFormat;
import java.util.Locale;

public class Budget {
    private String filePath;
    private double limit; 
    private NumberFormat money = NumberFormat.getCurrencyInstance(Locale.US);

    public Budget(String filePath) {
        this.filePath = filePath;
        this.limit = 0;
    }

    public double getLimit() {
        return limit;
    }

    public void load() {
        File file = new File(filePath);
        if (!file.exists()) {
            return;
        }
        try {
            limit = Double.parseDouble(Files.readString(file.toPath()).trim());
        } catch (IOException | NumberFormatException e) {
            System.out.println("Could not read budget, starting with no budget.");
            limit = 0;
        }
    }

    public void setLimit(double newLimit) {
        limit = newLimit;
        File file = new File(filePath);
        if (file.getParentFile() != null) {
            file.getParentFile().mkdirs(); 
        }
        try (PrintWriter writer = new PrintWriter(file)) {
            writer.println(limit);
        } catch (IOException e) {
            System.out.println("Could not save budget.");
        }
    }

    // warn at 80% so there's time to adjust before going over
    public String check(double spent) {
        if (limit <= 0) {
            return "No budget set. Choose option 5 to set one.";
        }
        int percent = (int) Math.round(spent / limit * 100);
        String summary = "Spent " + money.format(spent) + " of " + money.format(limit) + " (" + percent + "%)";
        if (spent > limit) {
            return summary + "\nWarning: you're over your budget this month.";
        } else if (percent >= 80) {
            return summary + "\nWarning: you're close to your budget this month.";
        }
        return summary;
    }
}
