package patterns.builder;

import models.Book;
import models.BookMetadata;
import enums.Category;

public class BookBuilder {
    
    // Required parameters
    private String bookId;
    private String title;
    private String author;
    private Category category;
    private String isbn;
    
    // Optional metadata
    private BookMetadata metadata;
    
    // Constructor with required parameters
    public BookBuilder(String bookId, String title, String author, Category category, String isbn) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.category = category;
        this.isbn = isbn;
        this.metadata = new BookMetadata();
    }
    
    // Builder methods for optional metadata
    public BookBuilder withEdition(String edition) {
        this.metadata.setEdition(edition);
        return this;
    }
    
    public BookBuilder withPublisher(String publisher) {
        this.metadata.setPublisher(publisher);
        return this;
    }
    
    public BookBuilder withPublicationYear(int year) {
        this.metadata.setPublicationYear(year);
        return this;
    }
    
    public BookBuilder withPageCount(int pageCount) {
        this.metadata.setPageCount(pageCount);
        return this;
    }
    
    public BookBuilder withLanguage(String language) {
        this.metadata.setLanguage(language);
        return this;
    }
    
    public BookBuilder withDescription(String description) {
        this.metadata.setDescription(description);
        return this;
    }
    
    public BookBuilder withAverageRating(double rating) {
        this.metadata.setAverageRating(rating);
        return this;
    }
    
    public BookBuilder addTag(String tag) {
        this.metadata.addTag(tag);
        return this;
    }
    
    public BookBuilder addReview(String review) {
        this.metadata.addReview(review);
        return this;
    }
    
    // Build method - creates the final Book object
    public Book build() {
        Book book = new Book(bookId, title, author, category, isbn);
        
        // Only set metadata if any optional field was set
        if (hasMetadata()) {
            book.setMetadata(metadata);
        }
        
        return book;
    }
    
    // Check if any metadata was added
    private boolean hasMetadata() {
        return metadata.getEdition() != null ||
               metadata.getPublisher() != null ||
               metadata.getPublicationYear() > 0 ||
               metadata.getPageCount() > 0 ||
               metadata.getLanguage() != null ||
               metadata.getDescription() != null ||
               metadata.getAverageRating() > 0 ||
               !metadata.getTags().isEmpty() ||
               !metadata.getReviews().isEmpty();
    }
    
    // Reset builder to create another book
    public BookBuilder reset(String bookId, String title, String author, Category category, String isbn) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.category = category;
        this.isbn = isbn;
        this.metadata = new BookMetadata();
        return this;
    }
}