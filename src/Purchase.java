import java.time.LocalDate;

public class Purchase {
    private LocalDate date;
    private String store;
    private String item;
    private String category;
    private double price;

    public Purchase(LocalDate date, String store, String item, String category, double price) {
        this.date = date;
        this.store = store;
        this.item = item;
        this.category = category;
        this.price = price;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getStore() {
        return store;
    }

    public String getItem() {
        return item;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }
}
