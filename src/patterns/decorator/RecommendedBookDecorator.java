package patterns.decorator;

public class RecommendedBookDecorator extends BookDecorator {
    
    private String recommendationReason;
    
    public RecommendedBookDecorator(BookComponent decoratedBook, String reason) {
        super(decoratedBook);
        this.recommendationReason = reason;
    }
    
    public RecommendedBookDecorator(BookComponent decoratedBook) {
        this(decoratedBook, "Highly recommended by librarians");
    }
    
    @Override
    public String getDisplayInfo() {
        return addRecommendedBadge(decoratedBook.getDisplayInfo());
    }
    
    @Override
    public double getPriorityScore() {
        return decoratedBook.getPriorityScore() * 1.3;
    }
    
    private String addRecommendedBadge(String bookInfo) {
        return "╔═══════════════════════════════════╗\n" +
               "║  👍 RECOMMENDED                   ║\n" +
               "║  " + recommendationReason + "     ║\n" +
               "╚═══════════════════════════════════╝\n" +
               bookInfo;
    }
}