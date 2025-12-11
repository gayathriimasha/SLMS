package patterns.command;

import models.Book;
import models.User;
import patterns.state.BookStateManager;

public class CancelReservationCommand implements Command {
    
    private Book book;
    private User user;
    private BookStateManager stateManager;
    private String previousReservedUserId;
    private boolean executed;
    
    public CancelReservationCommand(Book book, User user, BookStateManager stateManager) {
        this.book = book;
        this.user = user;
        this.stateManager = stateManager;
        this.executed = false;
    }
    
    @Override
    public void execute() {
        // Check if user actually reserved this book
        if (book.getReservedByUserId() == null || 
            !book.getReservedByUserId().equals(user.getUserId())) {
            System.out.println("✗ Cannot cancel: This book is not reserved by you!");
            return;
        }
        
        // Save previous state for undo
        previousReservedUserId = book.getReservedByUserId();
        
        // Use state manager to cancel reservation
        stateManager.cancelReservation(book);
        
        executed = true;
        System.out.println("✓ Cancel reservation command executed successfully!");
    }
    
    @Override
    public void undo() {
        if (!executed) {
            System.out.println("✗ Cannot undo: Command was not executed!");
            return;
        }
        
        // Restore the reservation
        book.setReservedByUserId(previousReservedUserId);
        book.setState(enums.BookState.RESERVED);
        
        executed = false;
        System.out.println("✓ Cancel reservation command undone successfully!");
    }
    
    @Override
    public String getCommandDescription() {
        return "Cancel Reservation - User: " + user.getName() + 
               " | Book: " + book.getTitle();
    }
    
    @Override
    public String getCommandType() {
        return "CANCEL_RESERVATION";
    }
}