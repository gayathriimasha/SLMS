package patterns.decorator;

public class SpecialEditionDecorator extends BookDecorator {
    
    private String editionDetails;
    
    public SpecialEditionDecorator(BookComponent decoratedBook, String editionDetails) {
        super(decoratedBook);
        this.editionDetails = editionDetails;
    }
    
    public SpecialEditionDecorator(BookComponent decoratedBook) {
        this(decoratedBook, "Limited Special Edition");
    }
    
    @Override
    public String getDisplayInfo() {
        return addSpecialEditionBadge(decoratedBook.getDisplayInfo());
    }
    
    @Override
    public double getPriorityScore() {
        return decoratedBook.getPriorityScore() * 1.4;
    }
    
    private String addSpecialEditionBadge(String bookInfo) {
        return "╔═══════════════════════════════════╗\n" +
               "║  💎 SPECIAL EDITION 💎            ║\n" +
               "║  " + editionDetails + "            ║\n" +
               "╚═══════════════════════════════════╝\n" +
               bookInfo;
    }
}
