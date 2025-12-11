package patterns.strategy;

public class FacultyFineStrategy implements FineCalculationStrategy {
    
    private static final double FINE_PER_DAY = 20.0;  // LKR 20/day for faculty
    
    @Override
    public double calculateFine(int daysOverdue) {
        if (daysOverdue <= 0) {
            return 0.0;
        }
        return daysOverdue * FINE_PER_DAY;
    }
    
    @Override
    public String getStrategyName() {
        return "Faculty Fine Strategy (LKR 20/day)";
    }
}
