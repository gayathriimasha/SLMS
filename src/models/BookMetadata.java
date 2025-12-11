package models;

import java.util.ArrayList;
import java.util.List;

public class BookMetadata {
    
    private String edition;
    private String publisher;
    private int publicationYear;
    private int pageCount;
    private String language;
    private List<String> tags;
    private List<String> reviews;
    private double averageRating;
    private String description;
    
    // Constructor
    public BookMetadata() {
        this.tags = new ArrayList<>();
        this.reviews = new ArrayList<>();
        this.averageRating = 0.0;
    }
    
    // Getters
    public String getEdition() {
        return edition;
    }
    
    public String getPublisher() {
        return publisher;
    }
    
    public int getPublicationYear() {
        return publicationYear;
    }
    
    public int getPageCount() {
        return pageCount;
    }
    
    public String getLanguage() {
        return language;
    }
    
    public List<String> getTags() {
        return tags;
    }
    
    public List<String> getReviews() {
        return reviews;
    }
    
    public double getAverageRating() {
        return averageRating;
    }
    
    public String getDescription() {
        return description;
    }
    
    // Setters
    public void setEdition(String edition) {
        this.edition = edition;
    }
    
    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }
    
    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }
    
    public void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }
    
    public void setLanguage(String language) {
        this.language = language;
    }
    
    public void addTag(String tag) {
        if (!tags.contains(tag)) {
            tags.add(tag);
        }
    }
    
    public void addReview(String review) {
        reviews.add(review);
    }
    
    public void setAverageRating(double averageRating) {
        this.averageRating = averageRating;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        
        if (edition != null) sb.append("\nEdition: ").append(edition);
        if (publisher != null) sb.append("\nPublisher: ").append(publisher);
        if (publicationYear > 0) sb.append("\nYear: ").append(publicationYear);
        if (pageCount > 0) sb.append("\nPages: ").append(pageCount);
        if (language != null) sb.append("\nLanguage: ").append(language);
        if (averageRating > 0) sb.append("\nRating: ").append(averageRating).append("/5.0");
        if (!tags.isEmpty()) sb.append("\nTags: ").append(String.join(", ", tags));
        if (description != null) sb.append("\nDescription: ").append(description);
        
        return sb.toString();
    }
}
