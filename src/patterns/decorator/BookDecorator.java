package patterns.decorator;

public abstract class BookDecorator implements BookComponent {
    
    protected BookComponent decoratedBook;
    
    public BookDecorator(BookComponent decoratedBook) {
        this.decoratedBook = decoratedBook;
    }
    
    @Override
    public String getDisplayInfo() {
        return decoratedBook.getDisplayInfo();
    }
    
    @Override
    public double getPriorityScore() {
        return decoratedBook.getPriorityScore();
    }
    
    @Override
    public String getBookId() {
        return decoratedBook.getBookId();
    }
}
