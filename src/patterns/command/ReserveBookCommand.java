package patterns.command;

import models.Book;
import models.User;
import patterns.state.BookStateManager;
import patterns.observer.NotificationService;

public class ReserveBookCommand implements Command {
    
    private Book book;
    private User user;
    private BookStateManager stateManager;
    private NotificationService notificationService;
    private boolean executed;
    
    public ReserveBookCommand(Book book, User user,
                             BookStateManager stateManager,
                             NotificationService notificationService) {
        this.book = book;
        this.user = user;
        this.stateManager = stateManager;
        this.notificationService = notificationService;
        this.executed = false;
    }
    
    @Override
    public void execute() {
        // Use state manager to reserve book
        stateManager.reserveBook(book, user.getUserId());
        
        // Send notification
        if (notificationService != null && book.getReservedByUserId() != null) {
            notificationService.notifyReservationSuccess(user.getUserId(), book);
        }
        
        executed = true;
        System.out.println("✓ Reserve command executed successfully!");
    }
    
    @Override
    public void undo() {
        if (!executed) {
            System.out.println("✗ Cannot undo: Command was not executed!");
            return;
        }
        
        // Cancel the reservation
        stateManager.cancelReservation(book);
        
        executed = false;
        System.out.println("✓ Reserve command undone successfully!");
    }
    
    @Override
    public String getCommandDescription() {
        return "Reserve Book - User: " + user.getName() + 
               " | Book: " + book.getTitle();
    }
    
    @Override
    public String getCommandType() {
        return "RESERVE";
    }
}
