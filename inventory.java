package inventory_system;
import java.util.*;
import java.io.*;
public class inventory {

    static String[] name = new String[100];
    static double[] price = new double[100];
    static int[] quantity = new int[100];
    static String[] location = new String[100];
    static int count = 0;

    static final String FILE_NAME = "inventory.txt";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        loadData(); // Load saved data

        String username, password;

        System.out.print("Enter username: ");
        username = sc.nextLine();

        System.out.print("Enter password: ");
        password = sc.nextLine();

        if (username.equals("user") && password.equals("id")) {
            adminMenu(sc);
        } else {
            userMenu(sc);
        }

        saveData(); // Save before exit
    }

    public static void adminMenu(Scanner sc) {
        int choice;

        do {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1) Add Product");
            System.out.println("2) View Product");
            System.out.println("3) Search");
            System.out.println("4) Update");
            System.out.println("5) Delete");
            System.out.println("6) Exit (Logout)");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: addProduct(sc); break;
                case 2: viewProducts(); break;
                case 3: searchProduct(sc); break;
                case 4: updateProduct(sc); break;
                case 5: deleteProduct(sc); break;
                case 6:
                    saveData(); // save on logout
                    System.out.println("Logging out...");
                    break;
                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 6);
    }

    public static void userMenu(Scanner sc) {
        int choice;

        do {
            System.out.println("\n--- User Menu ---");
            System.out.println("1) View Product");
            System.out.println("2) Search");
            System.out.println("3) Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: viewProducts(); break;
                case 2: searchProduct(sc); break;
                case 3: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice");
            }

        } while (choice != 3);
    }

    public static void addProduct(Scanner sc) {
        if (count < 100) {
            System.out.print("Enter product name: ");
            name[count] = sc.nextLine();

            System.out.print("Enter price: ");
            price[count] = sc.nextDouble();

            System.out.print("Enter quantity: ");
            quantity[count] = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter location: ");
            location[count] = sc.nextLine();

            count++;
            saveData(); // save immediately
            System.out.println("Product added");
        } else {
            System.out.println("Inventory full");
        }
    }

    public static void viewProducts() {
        if (count == 0) {
            System.out.println("No products available");
        } else {
            System.out.println("\nProducts:");
            for (int i = 0; i < count; i++) {
                System.out.println((i + 1) + ". Name: " + name[i] +
                        ", Price: " + price[i] +
                        ", Quantity: " + quantity[i] +
                        ", Location: " + location[i]);
            }
        }
    }

    public static void searchProduct(Scanner sc) {
        System.out.print("Enter product name to search: ");
        String key = sc.nextLine();
        boolean found = false;

        for (int i = 0; i < count; i++) {
            if (name[i].equalsIgnoreCase(key)) {
                System.out.println("Found -> Name: " + name[i] +
                        ", Price: " + price[i] +
                        ", Quantity: " + quantity[i] +
                        ", Location: " + location[i]);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Product not found");
        }
    }

    public static void updateProduct(Scanner sc) {
        viewProducts();
        System.out.print("Enter product number to update: ");
        int index = sc.nextInt();
        sc.nextLine();

        if (index > 0 && index <= count) {
            System.out.print("Enter new name: ");
            name[index - 1] = sc.nextLine();

            System.out.print("Enter new price: ");
            price[index - 1] = sc.nextDouble();

            System.out.print("Enter new quantity: ");
            quantity[index - 1] = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter new location: ");
            location[index - 1] = sc.nextLine();

            saveData();
            System.out.println("Product updated");
        } else {
            System.out.println("Invalid choice");
        }
    }

    public static void deleteProduct(Scanner sc) {
        viewProducts();
        System.out.print("Enter product number to delete: ");
        int index = sc.nextInt();
        sc.nextLine();

        if (index > 0 && index <= count) {
            for (int i = index - 1; i < count - 1; i++) {
                name[i] = name[i + 1];
                price[i] = price[i + 1];
                quantity[i] = quantity[i + 1];
                location[i] = location[i + 1];
            }
            count--;
            saveData();
            System.out.println("Product deleted");
        } else {
            System.out.println("Invalid choice");
        }
    }

    // SAVE DATA
    public static void saveData() {
        try {
            PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME));
            for (int i = 0; i < count; i++) {
                pw.println(name[i] + "," + price[i] + "," + quantity[i] + "," + location[i]);
            }
            pw.close();
        } catch (IOException e) {
            System.out.println("Error saving data");
        }
    }

    // LOAD DATA
    public static void loadData() {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) return;

            Scanner sc = new Scanner(file);
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] data = line.split(",");

                name[count] = data[0];
                price[count] = Double.parseDouble(data[1]);
                quantity[count] = Integer.parseInt(data[2]);
                location[count] = data[3];
                count++;
            }
            sc.close();
        } catch (Exception e) {
            System.out.println("Error loading data");
        }
    }
}

