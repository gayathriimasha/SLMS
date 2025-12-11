package patterns.observer;

import models.User;

public class UserObserver implements Observer {
    
    private User user;
    
    public UserObserver(User user) {
        this.user = user;
    }
    
    @Override
    public void update(String message) {
        System.out.println("\n📧 NOTIFICATION for " + user.getName() + " (" + user.getEmail() + ")");
        System.out.println("   Message: " + message);
        System.out.println("   ----------------------------------------");
    }
    
    @Override
    public String getObserverId() {
        return user.getUserId();
    }
    
    public User getUser() {
        return user;
    }
}
