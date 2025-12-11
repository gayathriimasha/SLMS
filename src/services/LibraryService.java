package services;

import models.Book;
import models.User;
import models.Transaction;
import enums.UserType;
import enums.BookState;
import patterns.strategy.FineCalculator;
import patterns.state.BookStateManager;
import patterns.observer.NotificationService;
import patterns.command.*;
import patterns.decorator.*;
import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;

public class LibraryService {
    
    private LibraryManager libraryManager;
    private UserManager userManager;
    private NotificationService notificationService;
    private CommandHistory commandHistory;
    private BookStateManager stateManager;
    
    public LibraryService() {
        this.libraryManager = new LibraryManager();
        this.userManager = new UserManager();
        this.notificationService = new NotificationService();
        this.commandHistory = new CommandHistory();
        this.stateManager = new BookStateManager(BookState.AVAILABLE);
    }
    
    // ========== USER OPERATIONS ==========
    
    public boolean registerUser(String name, String email, String contactNumber, UserType membershipType) {
        boolean result = userManager.addUser(name, email, contactNumber, membershipType);
        if (result) {
            User user = userManager.searchUserByEmail(email);
            if (user != null) {
                notificationService.registerUser(user);
            }
        }
        return result;
    }
    
    public User getUser(String userId) {
        return userManager.getUser(userId);
    }
    
    public List<User> getAllUsers() {
        return userManager.getAllUsers();
    }
    
    public boolean updateUser(String userId, String name, String email, String contactNumber, UserType membershipType) {
        return userManager.updateUser(userId, name, email, contactNumber, membershipType);
    }
    
    public boolean removeUser(String userId) {
        return userManager.removeUser(userId);
    }
    
    public List<User> searchUsersByName(String name) {
        return userManager.searchUsersByName(name);
    }
    
    // ========== BOOK OPERATIONS ==========
    
    public Book getBook(String bookId) {
        return libraryManager.getBook(bookId);
    }
    
    public List<Book> getAllBooks() {
        return libraryManager.getAllBooks();
    }
    
    public List<Book> getAvailableBooks() {
        return libraryManager.getAvailableBooks();
    }
    
    public boolean updateBook(String bookId, String title, String author, enums.Category category, String isbn) {
        return libraryManager.updateBook(bookId, title, author, category, isbn);
    }
    
    public boolean removeBook(String bookId) {
        return libraryManager.removeBook(bookId);
    }
    
    public List<Book> searchBooksByTitle(String title) {
        return libraryManager.searchBooksByTitle(title);
    }
    
    public List<Book> searchBooksByAuthor(String author) {
        return libraryManager.searchBooksByAuthor(author);
    }
// ========== BORROW OPERATION with MANUAL DATE ==========

public boolean borrowBook(String userId, String bookId, String borrowDate) {
    User user = userManager.getUser(userId);
    Book book = libraryManager.getBook(bookId);
    
    if (user == null) {
        System.out.println("✗ User not found!");
        return false;
    }
    
    if (book == null) {
        System.out.println("✗ Book not found!");
        return false;
    }
    
    // CHECK IF BOOK IS AVAILABLE
    if (book.getState() != BookState.AVAILABLE) {
        System.out.println("✗ Currently unavailable. Reserve this book to be notified upon its return.");
        return false;
    }
    
    if (user.getTotalFines() > 0) {
        System.out.println("✗ Cannot borrow: User has unpaid fines of LKR " + user.getTotalFines());
        System.out.println("  Please pay fines before borrowing.");
        return false;
    }
    
    // Calculate due date based on borrow date and user type
    LocalDate borrow = LocalDate.parse(borrowDate);
    LocalDate dueDate = borrow.plusDays(user.getBorrowingPeriod());
    String dueDateStr = dueDate.toString();
    
    // Create and execute borrow command
    BorrowBookCommand borrowCommand = new BorrowBookCommand(
        book, user, dueDateStr, stateManager, notificationService
    );
    
    commandHistory.executeCommand(borrowCommand);
    
    // Create transaction record
    if (book.getState() == BookState.BORROWED) {
        Transaction transaction = new Transaction(
            userId, bookId, borrowDate, dueDateStr, "BORROW"
        );
        libraryManager.addTransaction(transaction);
        return true;
    }
    
    return false;
}

    // Overloaded method for backward compatibility (uses today's date)
    public boolean borrowBook(String userId, String bookId) {
        return borrowBook(userId, bookId, LocalDate.now().toString());
    }
    
    // ========== RETURN OPERATION ==========
    
    public boolean returnBook(String userId, String bookId) {
        User user = userManager.getUser(userId);
        Book book = libraryManager.getBook(bookId);
        
        if (user == null) {
            System.out.println("✗ User not found!");
            return false;
        }
        
        if (book == null) {
            System.out.println("✗ Book not found!");
            return false;
        }
        
        // Find the borrow transaction
        List<Transaction> userTransactions = libraryManager.getTransactionsByUser(userId);
        Transaction borrowTransaction = null;
        
        for (Transaction t : userTransactions) {
            if (t.getBookId().equals(bookId) && 
                t.getTransactionType().equals("BORROW") && 
                t.getReturnDate() == null) {
                borrowTransaction = t;
                break;
            }
        }
        
        if (borrowTransaction == null) {
            System.out.println("✗ No active borrow record found for this book!");
            return false;
        }
        
        // Create fine calculator (Strategy Pattern)
        FineCalculator fineCalculator = new FineCalculator(user.getMembershipType());
        
        // Create and execute return command
        ReturnBookCommand returnCommand = new ReturnBookCommand(
            book, user, stateManager, notificationService, fineCalculator, borrowTransaction
        );
        
        commandHistory.executeCommand(returnCommand);
        
        return book.getState() != BookState.BORROWED || book.getCurrentBorrowerId() == null;
    }
    
    // ========== RESERVE OPERATION ==========
    
    public boolean reserveBook(String userId, String bookId) {
        User user = userManager.getUser(userId);
        Book book = libraryManager.getBook(bookId);
        
        if (user == null) {
            System.out.println("✗ User not found!");
            return false;
        }
        
        if (book == null) {
            System.out.println("✗ Book not found!");
            return false;
        }
        
        // Create and execute reserve command
        ReserveBookCommand reserveCommand = new ReserveBookCommand(
            book, user, stateManager, notificationService
        );
        
        commandHistory.executeCommand(reserveCommand);
        
        // Create transaction record
        if (book.getReservedByUserId() != null) {
            Transaction transaction = new Transaction(
                userId, bookId, LocalDate.now().toString(), null, "RESERVE"
            );
            libraryManager.addTransaction(transaction);
            return true;
        }
        
        return false;
    }
    
    // ========== CANCEL RESERVATION ==========
    
    public boolean cancelReservation(String userId, String bookId) {
        User user = userManager.getUser(userId);
        Book book = libraryManager.getBook(bookId);
        
        if (user == null) {
            System.out.println("✗ User not found!");
            return false;
        }
        
        if (book == null) {
            System.out.println("✗ Book not found!");
            return false;
        }
        
        // Create and execute cancel reservation command
        CancelReservationCommand cancelCommand = new CancelReservationCommand(
            book, user, stateManager
        );
        
        commandHistory.executeCommand(cancelCommand);
        
        return book.getReservedByUserId() == null;
    }
    
    // ========== DECORATOR PATTERN ==========
    
    public BookComponent decorateBookAsFeatured(Book book) {
        ConcreteBook concreteBook = new ConcreteBook(book);
        return new FeaturedBookDecorator(concreteBook);
    }
    
    public BookComponent decorateBookAsRecommended(Book book, String reason) {
        ConcreteBook concreteBook = new ConcreteBook(book);
        return new RecommendedBookDecorator(concreteBook, reason);
    }
    
    public BookComponent decorateBookAsSpecialEdition(Book book, String details) {
        ConcreteBook concreteBook = new ConcreteBook(book);
        return new SpecialEditionDecorator(concreteBook, details);
    }
    
    public BookComponent decorateBookAsBestseller(Book book, int copiesSold) {
        ConcreteBook concreteBook = new ConcreteBook(book);
        return new BestsellerDecorator(concreteBook, copiesSold);
    }
    
    public BookComponent decorateBookAsNewArrival(Book book) {
        ConcreteBook concreteBook = new ConcreteBook(book);
        return new NewArrivalDecorator(concreteBook);
    }
    
    public BookComponent decorateBookMultiple(Book book, boolean featured, boolean bestseller) {
        ConcreteBook concreteBook = new ConcreteBook(book);
        BookComponent decorated = concreteBook;
        
        if (featured) {
            decorated = new FeaturedBookDecorator(decorated);
        }
        if (bestseller) {
            decorated = new BestsellerDecorator(decorated, 15000);
        }
        
        return decorated;
    }
    
    // ========== NOTIFICATION OPERATIONS ==========
    
    public void sendOverdueNotifications() {
        List<Transaction> overdueTransactions = libraryManager.getOverdueTransactions();
        
        if (overdueTransactions.isEmpty()) {
            System.out.println("No overdue books found.");
            return;
        }
        
        System.out.println("\n📢 Sending overdue notifications...");
        for (Transaction transaction : overdueTransactions) {
            User user = userManager.getUser(transaction.getUserId());
            Book book = libraryManager.getBook(transaction.getBookId());
            
            if (user != null && book != null) {
                FineCalculator fineCalculator = new FineCalculator(user.getMembershipType());
                int daysOverdue = transaction.getDaysOverdue();
                double fine = fineCalculator.calculateFine(daysOverdue);
                
                notificationService.notifyOverdueBook(
                    user.getUserId(), book, daysOverdue, fine
                );
            }
        }
    }
    
    public void sendDueDateReminders() {
        List<Transaction> allTransactions = libraryManager.getAllTransactions();
        LocalDate today = LocalDate.now();
        
        System.out.println("\n📢 Checking for due date reminders...");
        for (Transaction transaction : allTransactions) {
            if (transaction.getReturnDate() != null) continue;
            
            try {
                LocalDate dueDate = LocalDate.parse(transaction.getDueDate());
                long daysUntilDue = java.time.temporal.ChronoUnit.DAYS.between(today, dueDate);
                
                if (daysUntilDue >= 0 && daysUntilDue <= 2) {
                    User user = userManager.getUser(transaction.getUserId());
                    Book book = libraryManager.getBook(transaction.getBookId());
                    
                    if (user != null && book != null) {
                        notificationService.notifyDueDateApproaching(
                            user.getUserId(), book, transaction.getDueDate()
                        );
                    }
                }
            } catch (Exception e) {
                // Skip invalid dates
            }
        }
    }
    
    // ========== REPORTS ==========
    
    public void generateMostBorrowedBooksReport(int limit) {
        System.out.println("\n========== MOST BORROWED BOOKS REPORT ==========");
        List<Map.Entry<String, Long>> mostBorrowed = libraryManager.getMostBorrowedBooks(limit);
        
        if (mostBorrowed.isEmpty()) {
            System.out.println("No borrowing data available.");
            return;
        }
        
        int rank = 1;
        for (Map.Entry<String, Long> entry : mostBorrowed) {
            Book book = libraryManager.getBook(entry.getKey());
            if (book != null) {
                System.out.println(rank + ". " + book.getTitle() + 
                                 " by " + book.getAuthor() + 
                                 " - Borrowed " + entry.getValue() + " times");
                rank++;
            }
        }
        System.out.println("===============================================\n");
    }
    
    public void generateActiveBorrowersReport() {
        System.out.println("\n========== ACTIVE BORROWERS REPORT ==========");
        List<User> activeBorrowers = userManager.getActiveBorrowers();
        
        if (activeBorrowers.isEmpty()) {
            System.out.println("No active borrowers.");
            return;
        }
        
        for (User user : activeBorrowers) {
            System.out.println("• " + user.getName() + " (" + user.getUserId() + ")");
            System.out.println("  Currently Borrowed: " + user.getCurrentBorrowedBooks().size() + " books");
            System.out.println("  Membership: " + user.getMembershipType());
            System.out.println("  ---");
        }
        System.out.println("Total Active Borrowers: " + activeBorrowers.size());
        System.out.println("============================================\n");
    }
    
    public void generateOverdueBooksReport() {
        System.out.println("\n========== OVERDUE BOOKS REPORT ==========");
        List<Transaction> overdueTransactions = libraryManager.getOverdueTransactions();
        
        if (overdueTransactions.isEmpty()) {
            System.out.println("No overdue books.");
            return;
        }
        
        for (Transaction transaction : overdueTransactions) {
            User user = userManager.getUser(transaction.getUserId());
            Book book = libraryManager.getBook(transaction.getBookId());
            
            if (user != null && book != null) {
                FineCalculator fineCalculator = new FineCalculator(user.getMembershipType());
                int daysOverdue = transaction.getDaysOverdue();
                double fine = fineCalculator.calculateFine(daysOverdue);
                
                System.out.println("• Book: " + book.getTitle());
                System.out.println("  Borrower: " + user.getName() + " (" + user.getUserId() + ")");
                System.out.println("  Due Date: " + transaction.getDueDate());
                System.out.println("  Days Overdue: " + daysOverdue);
                System.out.println("  Fine: LKR " + fine);
                System.out.println("  ---");
            }
        }
        System.out.println("Total Overdue Books: " + overdueTransactions.size());
        System.out.println("=========================================\n");
    }
    
    // ========== COMMAND HISTORY ==========
    
    public void displayCommandHistory() {
        commandHistory.displayHistory();
    }
    
    public void undoLastCommand() {
        commandHistory.undoLastCommand();
    }
    
    // ========== GETTERS ==========
    
    public LibraryManager getLibraryManager() {
        return libraryManager;
    }
    
    public UserManager getUserManager() {
        return userManager;
    }
    
    public NotificationService getNotificationService() {
        return notificationService;
    }
}