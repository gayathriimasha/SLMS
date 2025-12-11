package models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
    // Properties
    private String transactionId;
    private String userId;
    private String bookId;
    private String borrowDate;
    private String dueDate;
    private String returnDate;
    private double fineAmount;
    private String transactionType;  // "BORROW", "RETURN", "RESERVE", "CANCEL_RESERVATION"
    
    private static int transactionCounter = 1000;
    
    // Constructor for borrowing
    public Transaction(String userId, String bookId, String borrowDate, String dueDate, String transactionType) {
        this.transactionId = "TXN" + (++transactionCounter);
        this.userId = userId;
        this.bookId = bookId;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
        this.returnDate = null;
        this.fineAmount = 0.0;
        this.transactionType = transactionType;
    }
    
    // Getters
    public String getTransactionId() {
        return transactionId;
    }
    
    public String getUserId() {
        return userId;
    }
    
    public String getBookId() {
        return bookId;
    }
    
    public String getBorrowDate() {
        return borrowDate;
    }
    
    public String getDueDate() {
        return dueDate;
    }
    
    public String getReturnDate() {
        return returnDate;
    }
    
    public double getFineAmount() {
        return fineAmount;
    }
    
    public String getTransactionType() {
        return transactionType;
    }
    
    // Setters
    public void setReturnDate(String returnDate) {
        this.returnDate = returnDate;
    }
    
    public void setFineAmount(double fineAmount) {
        this.fineAmount = fineAmount;
    }
    
    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }
    
    // Check if transaction is overdue
    public boolean isOverdue() {
        if (returnDate != null) {
            return false;  // Already returned
        }
        
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDateTime due = LocalDateTime.parse(dueDate + "T00:00:00");
            LocalDateTime now = LocalDateTime.now();
            return now.isAfter(due);
        } catch (Exception e) {
            return false;
        }
    }
    
    // Calculate days overdue
    public int getDaysOverdue() {
        if (!isOverdue()) {
            return 0;
        }
        
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDateTime due = LocalDateTime.parse(dueDate + "T00:00:00");
            LocalDateTime now = LocalDateTime.now();
            
            long daysBetween = java.time.Duration.between(due, now).toDays();
            return (int) daysBetween;
        } catch (Exception e) {
            return 0;
        }
    }
    
    // Display transaction info
    @Override
    public String toString() {
        String info = "Transaction ID: " + transactionId +
                      "\nType: " + transactionType +
                      "\nUser ID: " + userId +
                      "\nBook ID: " + bookId +
                      "\nBorrow Date: " + borrowDate +
                      "\nDue Date: " + dueDate;
        
        if (returnDate != null) {
            info += "\nReturn Date: " + returnDate;
        }
        
        if (fineAmount > 0) {
            info += "\nFine Amount: LKR " + fineAmount;
        }
        
        if (isOverdue() && returnDate == null) {
            info += "\nSTATUS: OVERDUE (" + getDaysOverdue() + " days)";
        }
        
        return info;
    }
}
