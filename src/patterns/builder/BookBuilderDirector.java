package patterns.builder;

import models.Book;
import enums.Category;

public class BookBuilderDirector {
    
    // Create a simple book (no metadata)
    public static Book createSimpleBook(String bookId, String title, String author, 
                                       Category category, String isbn) {
        return new BookBuilder(bookId, title, author, category, isbn)
                .build();
    }
    
    // Create a basic book with essential metadata
    public static Book createBasicBook(String bookId, String title, String author,
                                      Category category, String isbn,
                                      String publisher, int year) {
        return new BookBuilder(bookId, title, author, category, isbn)
                .withPublisher(publisher)
                .withPublicationYear(year)
                .withLanguage("English")
                .build();
    }
    
    // Create a detailed book with full metadata
    public static Book createDetailedBook(String bookId, String title, String author,
                                         Category category, String isbn,
                                         String edition, String publisher, int year,
                                         int pageCount, String description) {
        return new BookBuilder(bookId, title, author, category, isbn)
                .withEdition(edition)
                .withPublisher(publisher)
                .withPublicationYear(year)
                .withPageCount(pageCount)
                .withLanguage("English")
                .withDescription(description)
                .build();
    }
    
    // Create a featured book with tags and reviews
    public static Book createFeaturedBook(String bookId, String title, String author,
                                         Category category, String isbn,
                                         String publisher, int year,
                                         double rating, String[] tags) {
        BookBuilder builder = new BookBuilder(bookId, title, author, category, isbn)
                .withPublisher(publisher)
                .withPublicationYear(year)
                .withLanguage("English")
                .withAverageRating(rating);
        
        // Add tags
        if (tags != null) {
            for (String tag : tags) {
                builder.addTag(tag);
            }
        }
        
        return builder.build();
    }
}
