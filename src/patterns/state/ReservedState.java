package patterns.state;

import enums.BookState;
import models.Book;

public class ReservedState implements BookStateInterface {
    
    @Override
    public void borrowBook(Book book, String userId, String dueDate) {
        // Only the person who reserved can borrow
        if (book.getReservedByUserId() != null && book.getReservedByUserId().equals(userId)) {
            book.setState(BookState.BORROWED);
            book.setCurrentBorrowerId(userId);
            book.setDueDate(dueDate);
            book.setReservedByUserId(null);  // Clear reservation
            book.addToBorrowedHistory(userId);
            System.out.println("✓ Reserved book borrowed successfully!");
        } else {
            System.out.println("✗ Book is reserved for another user. Cannot borrow.");
        }
    }
    
    @Override
    public void returnBook(Book book) {
        System.out.println("✗ Book is not currently borrowed. It's in reserved state.");
    }
    
    @Override
    public void reserveBook(Book book, String userId) {
        System.out.println("✗ Book is already reserved.");
    }
    
    @Override
    public void cancelReservation(Book book) {
        book.setReservedByUserId(null);
        book.setState(BookState.AVAILABLE);
        System.out.println("✓ Reservation cancelled. Book is now AVAILABLE!");
    }
    
    @Override
    public String getStateName() {
        return "RESERVED";
    }
}
