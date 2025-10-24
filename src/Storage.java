public interface Storage {
    boolean add(FoodItem item);
    FoodItem remove();
    FoodItem peek();
    void displayAll();
    FoodItem searchByName(String name);
    int size();
    boolean isFull();
    boolean isEmpty();
}
