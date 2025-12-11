package patterns.decorator;

public class BestsellerDecorator extends BookDecorator {
    
    private int copiesSold;
    
    public BestsellerDecorator(BookComponent decoratedBook, int copiesSold) {
        super(decoratedBook);
        this.copiesSold = copiesSold;
    }
    
    public BestsellerDecorator(BookComponent decoratedBook) {
        this(decoratedBook, 10000);
    }
    
    @Override
    public String getDisplayInfo() {
        return addBestsellerBadge(decoratedBook.getDisplayInfo());
    }
    
    @Override
    public double getPriorityScore() {
        return decoratedBook.getPriorityScore() * 1.6;
    }
    
    private String addBestsellerBadge(String bookInfo) {
        return "╔═══════════════════════════════════╗\n" +
               "║  🏆 BESTSELLER 🏆                ║\n" +
               "║  " + copiesSold + "+ copies sold           ║\n" +
               "╚═══════════════════════════════════╝\n" +
               bookInfo;
    }
}