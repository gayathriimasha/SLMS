package patterns.state;

import enums.BookState;
import models.Book;

public class AvailableState implements BookStateInterface {
    
    @Override
    public void borrowBook(Book book, String userId, String dueDate) {
        // Book is available, so we can borrow it
        book.setState(BookState.BORROWED);
        book.setCurrentBorrowerId(userId);
        book.setDueDate(dueDate);
        book.addToBorrowedHistory(userId);
        System.out.println("✓ Book borrowed successfully!");
    }
    
    @Override
    public void returnBook(Book book) {
        System.out.println("✗ Book is already available. Cannot return.");
    }
    
    @Override
    public void reserveBook(Book book, String userId) {
        System.out.println("✗ Book is available. No need to reserve. Please borrow directly.");
    }
    
    @Override
    public void cancelReservation(Book book) {
        System.out.println("✗ Book has no reservation to cancel.");
    }
    
    @Override
    public String getStateName() {
        return "AVAILABLE";
    }
}