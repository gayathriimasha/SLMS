package patterns.state;

import models.Book;

public interface BookStateInterface {
    void borrowBook(Book book, String userId, String dueDate);
    void returnBook(Book book);
    void reserveBook(Book book, String userId);
    void cancelReservation(Book book);
    String getStateName();
}
