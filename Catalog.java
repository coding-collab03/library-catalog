package genericLibraryCatalog;

import java.util.ArrayList;

//Generic Catalog class
//T must extend LibraryItem

public class Catalog<T extends LibraryItem<?>> {

 private ArrayList<T> items;

 // Constructor
 public Catalog() {
     items = new ArrayList<>();
 }

 // Add item
 public void addItem(T item) {
     items.add(item);
     System.out.println("Item added successfully.");
 }

 // Remove item
 public void removeItem(Object itemID) {

     boolean found = false;

     for (T item : items) {
         if (item.getItemID().equals(itemID)) {
             items.remove(item);
             System.out.println("Item removed successfully.");
             found = true;
             break;
         }
     }

     // Error handling if item does not exist
     if (!found) {
         System.out.println("Error: Item with ID " + itemID + " not found.");
     }
 }

 // Retrieve item
 public void getItem(Object itemID) {

     for (T item : items) {
         if (item.getItemID().equals(itemID)) {
             System.out.println("Item Found: " + item);
             return;
         }
     }

     System.out.println("Item not found.");
 }

 // Display catalog
 public void displayCatalog() {

     if (items.isEmpty()) {
         System.out.println("Catalog is empty.");
         return;
     }

     System.out.println("\nLibrary Catalog:");

     for (T item : items) {
         System.out.println(item);
     }
 }
}
