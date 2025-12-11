package models;

import enums.BookState;
import enums.Category;
import java.util.ArrayList;
import java.util.List;

public class Book {
    // Basic Properties
    private String bookId;
    private String title;
    private String author;
    private Category category;
    private String isbn;
    private BookState state;
    
    // History tracking
    private List<String> borrowedHistory;  // List of user IDs who borrowed this book
    
    // Current borrower info
    private String currentBorrowerId;
    private String dueDate;
    
    // Reservation info
    private String reservedByUserId;
    
    // Metadata (optional - for Builder Pattern)
    private BookMetadata metadata;
    
    // Constructor
    public Book(String bookId, String title, String author, Category category, String isbn) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.category = category;
        this.isbn = isbn;
        this.state = BookState.AVAILABLE;  // Default state
        this.borrowedHistory = new ArrayList<>();
        this.currentBorrowerId = null;
        this.dueDate = null;
        this.reservedByUserId = null;
        this.metadata = null;  // Optional metadata
    }
    
    // Getters
    public String getBookId() {
        return bookId;
    }
    
    public String getTitle() {
        return title;
    }
    
    public String getAuthor() {
        return author;
    }
    
    public Category getCategory() {
        return category;
    }
    
    public String getIsbn() {
        return isbn;
    }
    
    public BookState getState() {
        return state;
    }
    
    public List<String> getBorrowedHistory() {
        return borrowedHistory;
    }
    
    public String getCurrentBorrowerId() {
        return currentBorrowerId;
    }
    
    public String getDueDate() {
        return dueDate;
    }
    
    public String getReservedByUserId() {
        return reservedByUserId;
    }
    
    public BookMetadata getMetadata() {
        return metadata;
    }
    
    // Setters
    public void setTitle(String title) {
        this.title = title;
    }
    
    public void setAuthor(String author) {
        this.author = author;
    }
    
    public void setCategory(Category category) {
        this.category = category;
    }
    
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    
    public void setState(BookState state) {
        this.state = state;
    }
    
    public void setCurrentBorrowerId(String currentBorrowerId) {
        this.currentBorrowerId = currentBorrowerId;
    }
    
    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }
    
    public void setReservedByUserId(String reservedByUserId) {
        this.reservedByUserId = reservedByUserId;
    }
    
    public void setMetadata(BookMetadata metadata) {
        this.metadata = metadata;
    }
    
    // Helper method to add to borrowed history
    public void addToBorrowedHistory(String userId) {
        if (!borrowedHistory.contains(userId)) {
            borrowedHistory.add(userId);
        }
    }
    
    // Display book info (updated to include metadata)
    @Override
    public String toString() {
        String info = "Book ID: " + bookId + 
               "\nTitle: " + title + 
               "\nAuthor: " + author + 
               "\nCategory: " + category + 
               "\nISBN: " + isbn + 
               "\nState: " + state;
        
        // Add metadata if available
        if (metadata != null) {
            info += metadata.toString();
        }
        
        return info;
    }
}