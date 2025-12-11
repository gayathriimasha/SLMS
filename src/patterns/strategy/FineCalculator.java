package patterns.strategy;

import enums.UserType;

public class FineCalculator {
    
    private FineCalculationStrategy strategy;
    
    // Constructor
    public FineCalculator(UserType userType) {
        setStrategy(userType);
    }
    
    // Set strategy based on user type
    public void setStrategy(UserType userType) {
        switch (userType) {
            case STUDENT:
                this.strategy = new StudentFineStrategy();
                break;
            case FACULTY:
                this.strategy = new FacultyFineStrategy();
                break;
            case GUEST:
                this.strategy = new GuestFineStrategy();
                break;
            default:
                this.strategy = new StudentFineStrategy();
        }
    }
    
    // Calculate fine using current strategy
    public double calculateFine(int daysOverdue) {
        return strategy.calculateFine(daysOverdue);
    }
    
    // Get current strategy name
    public String getStrategyName() {
        return strategy.getStrategyName();
    }
}
