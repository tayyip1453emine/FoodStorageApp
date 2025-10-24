import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class MainApp {
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        FoodStorage storage = new FoodStorage();
        System.out.println("=== Food Storage App ===");

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Add food");
            System.out.println("2. Remove food");
            System.out.println("3. Peek (show front item)");
            System.out.println("4. Display all items");
            System.out.println("5. Search by name");
            System.out.println("6. Extra: Search by weight or date range");
            System.out.println("7. Exit");
            System.out.print("Choose (1-7): ");

            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1":
                    addFood(sc, storage);
                    break;
                case "2":
                    FoodItem removed = storage.remove();
                    if (removed == null) System.out.println("Storage is empty. Nothing removed.");
                    else System.out.println("Removed: " + removed);
                    break;
                case "3":
                    FoodItem top = storage.peek();
                    System.out.println(top == null ? "Storage is empty." : "Top item: " + top);
                    break;
                case "4":
                    storage.displayAll();
                    break;
                case "5":
                    System.out.print("Enter name to search: ");
                    String name = sc.nextLine().trim();
                    FoodItem found = storage.searchByName(name);
                    System.out.println(found == null ? "Not found." : found);
                    break;
                case "6":
                    System.out.println("a) Search by weight range\nb) Search by date range");
                    String sub = sc.nextLine().trim();
                    if (sub.equalsIgnoreCase("a")) {
                        try {
                            System.out.print("Min weight (g): ");
                            double min = Double.parseDouble(sc.nextLine().trim());
                            System.out.print("Max weight (g): ");
                            double max = Double.parseDouble(sc.nextLine().trim());
                            storage.searchByWeightRange(min, max);
                        } catch (NumberFormatException nfe) {
                            System.out.println("Invalid number input.");
                        }
                    } else {
                        try {
                            System.out.print("From date (yyyy-MM-dd): ");
                            LocalDate from = LocalDate.parse(sc.nextLine().trim(), DATE_FORMAT);
                            System.out.print("To date (yyyy-MM-dd): ");
                            LocalDate to = LocalDate.parse(sc.nextLine().trim(), DATE_FORMAT);
                            storage.searchByDateRange(from, to);
                        } catch (Exception e) {
                            System.out.println("Invalid date format.");
                        }
                    }
                    break;
                case "7":
                    System.out.println("Exiting. Bye!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void addFood(Scanner sc, FoodStorage storage) {
        if (storage.isFull()) {
            System.out.println("Storage is full. Can't add more items.");
            return;
        }
        try {
            System.out.print("Enter food name: ");
            String name = sc.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("Name cannot be empty.");
                return;
            }

            System.out.print("Enter weight in grams (e.g. 150): ");
            double weight = Double.parseDouble(sc.nextLine().trim());
            if (weight <= 0) {
                System.out.println("Weight must be positive.");
                return;
            }

            System.out.print("Enter best-before date (yyyy-MM-dd) (max 14 days from today): ");
            String dateStr = sc.nextLine().trim();
            LocalDate bestBefore = LocalDate.parse(dateStr, DATE_FORMAT);

            LocalDate today = LocalDate.now();
            LocalDate maxAllowed = today.plusDays(14);
            if (bestBefore.isBefore(today) || bestBefore.isAfter(maxAllowed)) {
                System.out.println("Best-before date must be between today and " + maxAllowed.toString());
                return;
            }

            FoodItem item = new FoodItem(name, weight, bestBefore);
            boolean ok = storage.add(item);
            if (ok) System.out.println("Added: " + item);
            else System.out.println("Could not add item (storage full or error).");

        } catch (NumberFormatException nfe) {
            System.out.println("Invalid number input.");
        } catch (DateTimeParseException dtpe) {
            System.out.println("Invalid date format.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
