import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        InventoryItem[] items = new InventoryItem[3];
        items[0] = new InventoryItem();
        items[0].setItemName("Sample A");
        items[1] = new InventoryItem("Sample B", 40, 100);
        items[2] = new InventoryItem("Sample C", 40, 100);

        for (int j = 0; j < items.length; j++) {
            System.out.println(items[j]);
        }
        Scanner scanner = new Scanner(System.in);
        int choice = -1;

        do {
            System.out.println("\n1. Display all objects");
            System.out.println("2. restock");
            System.out.println("3. sell");
            System.out.println("4. Check stockQuantity");
            System.out.println("5. Change maxStockCapacity");
            System.out.println("0. Exit");
            System.out.print("Select option: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Enter a number.");
                scanner.next(); // Очищаем неверный ввод
                continue;
            }
            choice = scanner.nextInt();

            if (choice == 0) {
                System.out.println("Exiting...");
                break;
            }

            if (choice == 1) {
                for (InventoryItem item : items) {
                    System.out.println(item);
                }
            } else if (choice >= 2 && choice <= 5) {
                System.out.print("Enter item ID: ");
                if (!scanner.hasNextInt()) {
                    System.out.println("Invalid ID.");
                    scanner.next();
                    continue;
                }
                int searchId = scanner.nextInt();

                InventoryItem selected = null;
                for (InventoryItem item : items) {
                    if (item.getItemId() == searchId) {
                        selected = item;
                        break;
                    }
                }

                if (selected == null) {
                    System.out.println("Object not found.");
                    continue;
                }

                switch (choice) {
                    case 2: // restock
                        System.out.print("Enter amount to restock: ");
                        if (!scanner.hasNextInt()) {
                            System.out.println("Invalid amount.");
                            scanner.next();
                            break;
                        }
                        int restockAmount = scanner.nextInt();
                        if (selected.restock(restockAmount)) {
                            System.out.println("Accepted; state = " + selected.getStockQuantity());
                        } else {
                            System.out.println("Rejected; unchanged");
                        }
                        break;

                    case 3: // sell
                        System.out.print("Enter amount to sell: ");
                        if (!scanner.hasNextInt()) {
                            System.out.println("Invalid amount.");
                            scanner.next();
                            break;
                        }
                        int sellAmount = scanner.nextInt();
                        if (selected.sell(sellAmount)) {
                            System.out.println("Accepted; state = " + selected.getStockQuantity());
                        } else {
                            System.out.println("Rejected; unchanged");
                        }
                        break;

                    case 4: // Check stockQuantity
                        System.out.println("Current stockQuantity: " + selected.getStockQuantity());
                        break;

                    case 5: // Change maxStockCapacity
                        System.out.print("Enter new maxStockCapacity: ");
                        if (!scanner.hasNextInt()) {
                            System.out.println("Invalid limit.");
                            scanner.next();
                            break;
                        }
                        int newLimit = scanner.nextInt();
                        int oldLimit = selected.getMaxStockCapacity();
                        selected.setMaxStockCapacity(newLimit);
                        if (selected.getMaxStockCapacity() != oldLimit || newLimit == oldLimit) {
                            System.out.println("Accepted; limit = " + selected.getMaxStockCapacity());
                        } else {
                            System.out.println("Rejected; unchanged");
                        }
                        break;
                }
            } else {
                System.out.println("Invalid menu option.");
            }

        } while (choice != 0);

        scanner.close();
    }
}