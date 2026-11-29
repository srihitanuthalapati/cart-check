import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.time.LocalDate;
import java.util.ArrayList;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVPrinter;
import org.apache.commons.csv.CSVRecord;

// commons csv instead of split(",") so items like "tee, white" don't break
public class PurchaseStore {
    private static final String[] HEADERS = {"date", "store", "item", "category", "price"};

    // 2 formats: it skips the header when reading, prints it when writing
    private static final CSVFormat READ_FORMAT = CSVFormat.DEFAULT.builder()
            .setHeader(HEADERS)
            .setSkipHeaderRecord(true)
            .build();

    private static final CSVFormat WRITE_FORMAT = CSVFormat.DEFAULT.builder()
            .setHeader(HEADERS)
            .build();

    private String filePath;
    private ArrayList<Purchase> purchases;

    public PurchaseStore(String filePath) {
        this.filePath = filePath;
        this.purchases = new ArrayList<>();
    }

    public ArrayList<Purchase> getPurchases() {
        return purchases;
    }

    // no file yet means the first run starts empty
    public void load() {
        File file = new File(filePath);
        if (!file.exists()) {
            return;
        }
        try (Reader reader = new FileReader(file);
             CSVParser parser = READ_FORMAT.parse(reader)) {
            for (CSVRecord row : parser) {
                // try per row so one bad row doesn't stop the rest from loading
                try {
                    LocalDate date = LocalDate.parse(row.get("date"));
                    double price = Double.parseDouble(row.get("price"));
                    purchases.add(new Purchase(date, row.get("store"), row.get("item"),
                            row.get("category"), price));
                } catch (Exception e) {
                    System.out.println("Skipping bad row on line " + row.getRecordNumber());
                }
            }
        } catch (Exception e) {
            System.out.println("Could not read " + filePath + ", starting with the purchases read so far.");
        }
    }

    // save on every add & rewriting the whole file is simpler than appending
    public void add(Purchase purchase) {
        purchases.add(purchase);
        save();
    }

    public void save() {
        File file = new File(filePath);
        if (file.getParentFile() != null) {
            file.getParentFile().mkdirs(); 
        }
        try (Writer writer = new FileWriter(file);
             CSVPrinter printer = new CSVPrinter(writer, WRITE_FORMAT)) {
            for (Purchase p : purchases) {
                printer.printRecord(p.getDate(), p.getStore(), p.getItem(), p.getCategory(), p.getPrice());
            }
        } catch (IOException e) {
            System.out.println("Could not save to " + filePath);
        }
    }
}
