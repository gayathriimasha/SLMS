package patterns.decorator;

public interface BookComponent {
    String getDisplayInfo();
    double getPriorityScore();  // Used for sorting/featuring books
    String getBookId();
}