import java.util.ArrayList;
import java.util.Scanner;

public class InventoryManager {

    static ArrayList<Product> inventory = new ArrayList<>();

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n=== Inventory Manager ===");
            System.out.println("1. View Inventory");
            System.out.println("2. Add Product");
            System.out.println("3. Remove Product");
            System.out.println("4. Search Product");
            System.out.println("5. Exit");

            System.out.print("\nChoose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    viewInventory();
                    break;

                case 2:
                    addProduct();
                    break;

                case 3:
                    removeProduct();
                    break;

                case 4:
                    searchProduct();
                    break;

                case 5:
                    System.out.println("Goodbye!");
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    static void viewInventory() {

        System.out.println("\n=== Current Inventory ===");

        if (inventory.isEmpty()) {
            System.out.println("Inventory is empty.");
        } else {

            for (Product product : inventory) {
                System.out.println(product);
            }
        }
    }

    static void addProduct() {

        System.out.print("Product Name: ");
        String name = scanner.nextLine();

        System.out.print("Category: ");
        String category = scanner.nextLine();

        System.out.print("Quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine();

        Product product =
            new Product(name, category, quantity);

        inventory.add(product);

        System.out.println("\nProduct added successfully.");
    }

    static void removeProduct() {

        System.out.print("Enter product name: ");

        String searchName = scanner.nextLine();

        Product foundProduct = null;

        for (Product product : inventory) {

            if (
                product.getName()
                    .equalsIgnoreCase(searchName)
            ) {
                foundProduct = product;
                break;
            }
        }

        if (foundProduct != null) {

            inventory.remove(foundProduct);

            System.out.println(
                foundProduct.getName()
                    + " removed."
            );

        } else {

            System.out.println("Product not found.");
        }
    }

    static void searchProduct() {

        System.out.print("Enter product name: ");

        String searchName = scanner.nextLine();

        for (Product product : inventory) {

            if (
                product.getName()
                    .equalsIgnoreCase(searchName)
            ) {

                System.out.println("\nProduct Found:");

                System.out.println(product);

                return;
            }
        }

        System.out.println("Product not found.");
    }
}