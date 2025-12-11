package patterns.decorator;

import models.Book;

public class ConcreteBook implements BookComponent {
    
    private Book book;
    
    public ConcreteBook(Book book) {
        this.book = book;
    }
    
    @Override
    public String getDisplayInfo() {
        return book.toString();
    }
    
    @Override
    public double getPriorityScore() {
        return 1.0;  // Base priority score
    }
    
    @Override
    public String getBookId() {
        return book.getBookId();
    }
    
    // Get the wrapped book
    public Book getBook() {
        return book;
    }
}
