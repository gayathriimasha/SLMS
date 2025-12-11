package models;

import enums.UserType;
import java.util.ArrayList;
import java.util.List;

public class User {
    // Basic Properties
    private String userId;
    private String name;
    private String email;
    private String contactNumber;
    private UserType membershipType;
    
    // Borrowing tracking
    private List<String> currentBorrowedBooks;  // List of Book IDs currently borrowed
    private List<String> borrowedBooksHistory;  // Complete history of borrowed books
    
    // Fines
    private double totalFines;
    
    // Constructor
    public User(String userId, String name, String email, String contactNumber, UserType membershipType) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.contactNumber = contactNumber;
        this.membershipType = membershipType;
        this.currentBorrowedBooks = new ArrayList<>();
        this.borrowedBooksHistory = new ArrayList<>();
        this.totalFines = 0.0;
    }
    
    // Getters
    public String getUserId() {
        return userId;
    }
    
    public String getName() {
        return name;
    }
    
    public String getEmail() {
        return email;
    }
    
    public String getContactNumber() {
        return contactNumber;
    }
    
    public UserType getMembershipType() {
        return membershipType;
    }
    
    public List<String> getCurrentBorrowedBooks() {
        return currentBorrowedBooks;
    }
    
    public List<String> getBorrowedBooksHistory() {
        return borrowedBooksHistory;
    }
    
    public double getTotalFines() {
        return totalFines;
    }
    
    // Setters
    public void setName(String name) {
        this.name = name;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }
    
    public void setMembershipType(UserType membershipType) {
        this.membershipType = membershipType;
    }
    
    public void setTotalFines(double totalFines) {
        this.totalFines = totalFines;
    }
    
    // Helper methods
    public void addCurrentBorrowedBook(String bookId) {
        if (!currentBorrowedBooks.contains(bookId)) {
            currentBorrowedBooks.add(bookId);
        }
    }
    
    public void removeCurrentBorrowedBook(String bookId) {
        currentBorrowedBooks.remove(bookId);
    }
    
    public void addToBorrowedHistory(String bookId) {
        if (!borrowedBooksHistory.contains(bookId)) {
            borrowedBooksHistory.add(bookId);
        }
    }
    
    public void addFine(double fine) {
        this.totalFines += fine;
    }
    
    public void payFine(double amount) {
        this.totalFines -= amount;
        if (this.totalFines < 0) {
            this.totalFines = 0;
        }
    }
    
    // Get borrowing limit based on membership type
    public int getBorrowingLimit() {
        switch (membershipType) {
            case STUDENT:
                return 3;  // Students can borrow 3 books
            case FACULTY:
                return 5;  // Faculty can borrow 5 books
            case GUEST:
                return 2;  // Guests can borrow 2 books
            default:
                return 0;
        }
    }
    
    // Get borrowing period (in days) based on membership type
    public int getBorrowingPeriod() {
        switch (membershipType) {
            case STUDENT:
                return 14;  // 14 days
            case FACULTY:
                return 30;  // 30 days
            case GUEST:
                return 7;   // 7 days
            default:
                return 0;
        }
    }
    
    // Check if user can borrow more books
    public boolean canBorrowMore() {
        return currentBorrowedBooks.size() < getBorrowingLimit();
    }
    
    // Display user info
    @Override
    public String toString() {
        return "User ID: " + userId + 
               "\nName: " + name + 
               "\nEmail: " + email + 
               "\nContact: " + contactNumber + 
               "\nMembership: " + membershipType +
               "\nBorrowed Books: " + currentBorrowedBooks.size() + "/" + getBorrowingLimit() +
               "\nTotal Fines: LKR " + totalFines;
    }
}