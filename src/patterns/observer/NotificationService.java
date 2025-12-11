package patterns.observer;

import models.Book;
import models.User;
import models.Transaction;

public class NotificationService {
    
    private NotificationManager notificationManager;
    
    public NotificationService() {
        this.notificationManager = new NotificationManager();
    }
    
    // Register user for notifications
    public void registerUser(User user) {
        UserObserver observer = new UserObserver(user);
        notificationManager.registerObserver(observer);
    }
    
    // Unregister user
    public void unregisterUser(String userId) {
        for (Observer observer : notificationManager.getObservers()) {
            if (observer.getObserverId().equals(userId)) {
                notificationManager.unregisterObserver(observer);
                return;
            }
        }
    }
    
    // Notify about overdue book
    public void notifyOverdueBook(String userId, Book book, int daysOverdue, double fine) {
        String message = "️ OVERDUE ALERT!\n" +
                        "   Book: " + book.getTitle() + " (ID: " + book.getBookId() + ")\n" +
                        "   Days Overdue: " + daysOverdue + "\n" +
                        "   Fine Amount: LKR " + fine + "\n" +
                        "   Please return the book immediately!";
        notificationManager.notifyObserver(userId, message);
    }
    
    // Notify about due date approaching
    public void notifyDueDateApproaching(String userId, Book book, String dueDate) {
        String message = " DUE DATE REMINDER!\n" +
                        "   Book: " + book.getTitle() + " (ID: " + book.getBookId() + ")\n" +
                        "   Due Date: " + dueDate + "\n" +
                        "   Please return or renew the book soon!";
        notificationManager.notifyObserver(userId, message);
    }
    
    // Notify about reserved book availability
    public void notifyReservedBookAvailable(String userId, Book book) {
        String message = " RESERVED BOOK AVAILABLE!\n" +
                        "   Book: " + book.getTitle() + " (ID: " + book.getBookId() + ")\n" +
                        "   Your reserved book is now available for borrowing.\n" +
                        "   Please collect it within 24 hours!";
        notificationManager.notifyObserver(userId, message);
    }
    
    // Notify about successful borrow
    public void notifyBorrowSuccess(String userId, Book book, String dueDate) {
        String message = " BOOK BORROWED SUCCESSFULLY!\n" +
                        "   Book: " + book.getTitle() + " (ID: " + book.getBookId() + ")\n" +
                        "   Due Date: " + dueDate + "\n" +
                        "   Enjoy your reading!";
        notificationManager.notifyObserver(userId, message);
    }
    
    // Notify about successful return
    public void notifyReturnSuccess(String userId, Book book, double fine) {
        String message = "✓ BOOK RETURNED SUCCESSFULLY!\n" +
                        "   Book: " + book.getTitle() + " (ID: " + book.getBookId() + ")";
        if (fine > 0) {
            message += "\n   Fine Charged: LKR " + fine;
        }
        message += "\n   Thank you for returning on time!";
        notificationManager.notifyObserver(userId, message);
    }
    
    // Notify about reservation success
    public void notifyReservationSuccess(String userId, Book book) {
        String message = " BOOK RESERVED SUCCESSFULLY!\n" +
                        "   Book: " + book.getTitle() + " (ID: " + book.getBookId() + ")\n" +
                        "   You'll be notified when the book becomes available!";
        notificationManager.notifyObserver(userId, message);
    }
    
    // Broadcast message to all users
    public void broadcastMessage(String message) {
        notificationManager.notifyAllObservers(message);
    }
    
    // Get notification manager
    public NotificationManager getNotificationManager() {
        return notificationManager;
    }
}
