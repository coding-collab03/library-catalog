package genericLibraryCatalog;

//Generic LibraryItem class
//T represents the type of itemID (Integer, String, etc.)

public class LibraryItem<T> {

 private String title;
 private String author;
 private T itemID;

 // Constructor
 public LibraryItem(String title, String author, T itemID) {
     this.title = title;
     this.author = author;
     this.itemID = itemID;
 }

 // Getter methods
 public String getTitle() {
     return title;
 }

 public String getAuthor() {
     return author;
 }

 public T getItemID() {
     return itemID;
 }

 // Display item details
 @Override
 public String toString() {
     return "ID: " + itemID + ", Title: " + title + ", Author: " + author;
 }
}