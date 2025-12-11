package patterns.strategy;

public class GuestFineStrategy implements FineCalculationStrategy {
    
    private static final double FINE_PER_DAY = 100.0;  // LKR 100/day for guests
    
    @Override
    public double calculateFine(int daysOverdue) {
        if (daysOverdue <= 0) {
            return 0.0;
        }
        return daysOverdue * FINE_PER_DAY;
    }
    
    @Override
    public String getStrategyName() {
        return "Guest Fine Strategy (LKR 100/day)";
    }
}
