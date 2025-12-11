package patterns.strategy;

public class StudentFineStrategy implements FineCalculationStrategy {
    
    private static final double FINE_PER_DAY = 50.0;  // LKR 50/day for students
    
    @Override
    public double calculateFine(int daysOverdue) {
        if (daysOverdue <= 0) {
            return 0.0;
        }
        return daysOverdue * FINE_PER_DAY;
    }
    
    @Override
    public String getStrategyName() {
        return "Student Fine Strategy (LKR 50/day)";
    }
}
