package patterns.command;

import models.Book;
import models.User;
import patterns.state.BookStateManager;
import patterns.observer.NotificationService;
import patterns.strategy.FineCalculator;
import models.Transaction;

public class ReturnBookCommand implements Command {
    
    private Book book;
    private User user;
    private BookStateManager stateManager;
    private NotificationService notificationService;
    private FineCalculator fineCalculator;
    private Transaction transaction;
    private double fineCharged;
    private boolean executed;
    
    public ReturnBookCommand(Book book, User user, 
                            BookStateManager stateManager,
                            NotificationService notificationService,
                            FineCalculator fineCalculator,
                            Transaction transaction) {
        this.book = book;
        this.user = user;
        this.stateManager = stateManager;
        this.notificationService = notificationService;
        this.fineCalculator = fineCalculator;
        this.transaction = transaction;
        this.fineCharged = 0.0;
        this.executed = false;
    }
    
    @Override
    public void execute() {
        // Check if user actually borrowed this book
        if (!user.getCurrentBorrowedBooks().contains(book.getBookId())) {
            System.out.println("✗ Cannot return: User didn't borrow this book!");
            return;
        }
        
        // Calculate fine if overdue
        if (transaction.isOverdue()) {
            int daysOverdue = transaction.getDaysOverdue();
            fineCharged = fineCalculator.calculateFine(daysOverdue);
            user.addFine(fineCharged);
            transaction.setFineAmount(fineCharged);
            System.out.println("⚠️ Book is " + daysOverdue + " days overdue!");
            System.out.println("   Fine charged: LKR " + fineCharged);
        }
        
        // Update transaction
        transaction.setReturnDate(java.time.LocalDate.now().toString());
        
        // Use state manager to return book
        stateManager.returnBook(book);
        
        // Remove from user's current borrowed books
        user.removeCurrentBorrowedBook(book.getBookId());
        
        // If book is now reserved, notify the reserved user
        if (book.getState() == enums.BookState.RESERVED && book.getReservedByUserId() != null) {
            notificationService.notifyReservedBookAvailable(book.getReservedByUserId(), book);
        }
        
        // Send return notification to current user
        if (notificationService != null) {
            notificationService.notifyReturnSuccess(user.getUserId(), book, fineCharged);
        }
        
        executed = true;
        System.out.println("✓ Return command executed successfully!");
    }
    
    @Override
    public void undo() {
        if (!executed) {
            System.out.println("✗ Cannot undo: Command was not executed!");
            return;
        }
        
        // Undo the return (re-borrow the book)
        user.addCurrentBorrowedBook(book.getBookId());
        book.setCurrentBorrowerId(user.getUserId());
        book.setState(enums.BookState.BORROWED);
        
        // Refund fine if charged
        if (fineCharged > 0) {
            user.payFine(fineCharged);
            System.out.println("✓ Fine refunded: LKR " + fineCharged);
        }
        
        executed = false;
        System.out.println("✓ Return command undone successfully!");
    }
    
    @Override
    public String getCommandDescription() {
        return "Return Book - User: " + user.getName() + 
               " | Book: " + book.getTitle() +
               (fineCharged > 0 ? " | Fine: LKR " + fineCharged : "");
    }
    
    @Override
    public String getCommandType() {
        return "RETURN";
    }
}