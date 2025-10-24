import java.time.LocalDate;
import java.util.LinkedList;
import java.util.Queue;

public class FoodStorage implements Storage {
    private final int CAPACITY = 8;
    private Queue<FoodItem> queue;

    public FoodStorage() {
        queue = new LinkedList<>();
    }

    @Override
    public boolean add(FoodItem item) {
        if (queue.size() >= CAPACITY) return false;
        return queue.offer(item);
    }

    @Override
    public FoodItem remove() {
        return queue.poll();
    }

    @Override
    public FoodItem peek() {
        return queue.peek();
    }

    @Override
    public void displayAll() {
        if (queue.isEmpty()) {
            System.out.println("Storage is empty.");
            return;
        }
        System.out.println("Items in storage:");
        for (FoodItem f : queue) {
            System.out.println(f);
        }
    }

    @Override
    public FoodItem searchByName(String name) {
        for (FoodItem f : queue) {
            if (f.getName().equalsIgnoreCase(name)) return f;
        }
        return null;
    }

    @Override
    public int size() { return queue.size(); }
    @Override
    public boolean isFull() { return queue.size() >= CAPACITY; }
    @Override
    public boolean isEmpty() { return queue.isEmpty(); }

    public void searchByWeightRange(double min, double max) {
        boolean found = false;
        for (FoodItem f : queue) {
            if (f.getWeight() >= min && f.getWeight() <= max) {
                System.out.println(f);
                found = true;
            }
        }
        if (!found) System.out.println("No items found in that weight range.");
    }

    public void searchByDateRange(LocalDate from, LocalDate to) {
        boolean found = false;
        for (FoodItem f : queue) {
            if ((f.getBestBefore().isEqual(from) || f.getBestBefore().isAfter(from)) &&
                (f.getBestBefore().isEqual(to) || f.getBestBefore().isBefore(to))) {
                System.out.println(f);
                found = true;
            }
        }
        if (!found) System.out.println("No items found in that date range.");
    }
}
