package patterns.state;

import enums.BookState;
import models.Book;

public class BookStateManager {
    
    private BookStateInterface currentState;
    
    public BookStateManager(BookState initialState) {
        setState(initialState);
    }
    
    // Set state based on BookState enum
    public void setState(BookState state) {
        switch (state) {
            case AVAILABLE:
                this.currentState = new AvailableState();
                break;
            case BORROWED:
                this.currentState = new BorrowedState();
                break;
            case RESERVED:
                this.currentState = new ReservedState();
                break;
            default:
                this.currentState = new AvailableState();
        }
    }
    
    // Update state from book's current state
    public void updateFromBook(Book book) {
        setState(book.getState());
    }
    
    // Delegate operations to current state
    public void borrowBook(Book book, String userId, String dueDate) {
        updateFromBook(book);
        currentState.borrowBook(book, userId, dueDate);
    }
    
    public void returnBook(Book book) {
        updateFromBook(book);
        currentState.returnBook(book);
    }
    
    public void reserveBook(Book book, String userId) {
        updateFromBook(book);
        currentState.reserveBook(book, userId);
    }
    
    public void cancelReservation(Book book) {
        updateFromBook(book);
        currentState.cancelReservation(book);
    }
    
    public String getCurrentStateName() {
        return currentState.getStateName();
    }
}