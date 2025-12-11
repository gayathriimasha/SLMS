package patterns.state;

import enums.BookState;
import models.Book;

public class BorrowedState implements BookStateInterface {
    
    @Override
    public void borrowBook(Book book, String userId, String dueDate) {
        System.out.println("✗ Book is already borrowed. Please reserve or wait for return.");
    }
    
    @Override
    public void returnBook(Book book) {
        // Check if there's a reservation
        if (book.getReservedByUserId() != null) {
            // Move to reserved state
            book.setState(BookState.RESERVED);
            System.out.println("✓ Book returned and moved to RESERVED state for user: " + book.getReservedByUserId());
        } else {
            // Move to available state
            book.setState(BookState.AVAILABLE);
            System.out.println("✓ Book returned and is now AVAILABLE!");
        }
        
        // Clear borrower info
        book.setCurrentBorrowerId(null);
        book.setDueDate(null);
    }
    
    @Override
    public void reserveBook(Book book, String userId) {
        // Can reserve a borrowed book
        if (book.getReservedByUserId() != null) {
            System.out.println("✗ Book is already reserved by another user.");
        } else {
            book.setReservedByUserId(userId);
            System.out.println("✓ Book reserved successfully! You'll be notified when available.");
        }
    }
    
    @Override
    public void cancelReservation(Book book) {
        if (book.getReservedByUserId() != null) {
            book.setReservedByUserId(null);
            System.out.println("✓ Reservation cancelled successfully!");
        } else {
            System.out.println("✗ No reservation to cancel.");
        }
    }
    
    @Override
    public String getStateName() {
        return "BORROWED";
    }
}
