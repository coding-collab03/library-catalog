package genericLibraryCatalog;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Generic catalog storing LibraryItem objects
        Catalog<LibraryItem<Integer>> catalog = new Catalog<>();

        int choice;

        do {

            System.out.println("\n===== Library Catalog Menu =====");
            System.out.println("1. Add Item");
            System.out.println("2. Remove Item");
            System.out.println("3. View Item");
            System.out.println("4. View Catalog");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    // Add new item
                    System.out.print("Enter Item ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Title: ");
                    String title = scanner.nextLine();

                    System.out.print("Enter Author: ");
                    String author = scanner.nextLine();

                    LibraryItem<Integer> newItem =
                            new LibraryItem<>(title, author, id);

                    catalog.addItem(newItem);
                    break;

                case 2:
                    // Remove item
                    System.out.print("Enter Item ID to remove: ");
                    int removeID = scanner.nextInt();
                    catalog.removeItem(removeID);
                    break;

                case 3:
                    // Retrieve item
                    System.out.print("Enter Item ID to search: ");
                    int searchID = scanner.nextInt();
                    catalog.getItem(searchID);
                    break;

                case 4:
                    // Display catalog
                    catalog.displayCatalog();
                    break;

                case 5:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);

        scanner.close();
    }
}