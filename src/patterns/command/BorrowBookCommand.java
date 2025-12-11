package patterns.command;

import models.Book;
import models.User;
import patterns.state.BookStateManager;
import patterns.observer.NotificationService;

public class BorrowBookCommand implements Command {
    
    private Book book;
    private User user;
    private String dueDate;
    private BookStateManager stateManager;
    private NotificationService notificationService;
    private boolean executed;
    
    public BorrowBookCommand(Book book, User user, String dueDate, 
                            BookStateManager stateManager, 
                            NotificationService notificationService) {
        this.book = book;
        this.user = user;
        this.dueDate = dueDate;
        this.stateManager = stateManager;
        this.notificationService = notificationService;
        this.executed = false;
    }
    
    @Override
    public void execute() {
        // Check if user can borrow more books
        if (!user.canBorrowMore()) {
            System.out.println("✗ Cannot borrow: User has reached borrowing limit!");
            return;
        }
        
        // Use state manager to borrow book
        stateManager.borrowBook(book, user.getUserId(), dueDate);
        
        // Add to user's borrowed books
        user.addCurrentBorrowedBook(book.getBookId());
        user.addToBorrowedHistory(book.getBookId());
        
        // Send notification
        if (notificationService != null) {
            notificationService.notifyBorrowSuccess(user.getUserId(), book, dueDate);
        }
        
        executed = true;
        System.out.println("✓ Borrow command executed successfully!");
    }
    
    @Override
    public void undo() {
        if (!executed) {
            System.out.println("✗ Cannot undo: Command was not executed!");
            return;
        }
        
        // Undo the borrow (simulate return without fine)
        user.removeCurrentBorrowedBook(book.getBookId());
        book.setCurrentBorrowerId(null);
        book.setDueDate(null);
        book.setState(enums.BookState.AVAILABLE);
        
        executed = false;
        System.out.println("✓ Borrow command undone successfully!");
    }
    
    @Override
    public String getCommandDescription() {
        return "Borrow Book - User: " + user.getName() + 
               " | Book: " + book.getTitle() + 
               " | Due: " + dueDate;
    }
    
    @Override
    public String getCommandType() {
        return "BORROW";
    }
}
