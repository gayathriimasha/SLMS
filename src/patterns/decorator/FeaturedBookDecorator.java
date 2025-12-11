package patterns.decorator;

public class FeaturedBookDecorator extends BookDecorator {
    
    public FeaturedBookDecorator(BookComponent decoratedBook) {
        super(decoratedBook);
    }
    
    @Override
    public String getDisplayInfo() {
        return addFeaturedBadge(decoratedBook.getDisplayInfo());
    }
    
    @Override
    public double getPriorityScore() {
        return decoratedBook.getPriorityScore() * 1.5;
    }
    
    private String addFeaturedBadge(String bookInfo) {
        return "╔═══════════════════════════════════╗\n" +
               "║  ⭐ FEATURED BOOK ⭐              ║\n" +
               "╚═══════════════════════════════════╝\n" +
               bookInfo;
    }
}