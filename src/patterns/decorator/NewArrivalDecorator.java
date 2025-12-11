package patterns.decorator;

import java.time.LocalDate;

public class NewArrivalDecorator extends BookDecorator {
    
    private String arrivalDate;
    
    public NewArrivalDecorator(BookComponent decoratedBook, String arrivalDate) {
        super(decoratedBook);
        this.arrivalDate = arrivalDate;
    }
    
    public NewArrivalDecorator(BookComponent decoratedBook) {
        this(decoratedBook, LocalDate.now().toString());
    }
    
    @Override
    public String getDisplayInfo() {
        return addNewArrivalBadge(decoratedBook.getDisplayInfo());
    }
    
    @Override
    public double getPriorityScore() {
        return decoratedBook.getPriorityScore() * 1.2;
    }
    
    private String addNewArrivalBadge(String bookInfo) {
        return "╔═══════════════════════════════════╗\n" +
               "║  🆕 NEW ARRIVAL                   ║\n" +
               "║  Added on: " + arrivalDate + "        ║\n" +
               "╚═══════════════════════════════════╝\n" +
               bookInfo;
    }
}