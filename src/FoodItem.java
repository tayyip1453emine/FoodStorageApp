import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FoodItem {
    private String name;
    private double weight;
    private LocalDate bestBefore;
    private LocalDateTime timeAdded;

    public FoodItem(String name, double weight, LocalDate bestBefore) {
        this.name = name;
        this.weight = weight;
        this.bestBefore = bestBefore;
        this.timeAdded = LocalDateTime.now();
    }

    public String getName() { return name; }
    public double getWeight() { return weight; }
    public LocalDate getBestBefore() { return bestBefore; }
    public LocalDateTime getTimeAdded() { return timeAdded; }

    @Override
    public String toString() {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return String.format("Name: %s, Weight: %.1fg, BestBefore: %s, TimeAdded: %s",
                name, weight, bestBefore.toString(), timeAdded.format(dtf));
    }
}
