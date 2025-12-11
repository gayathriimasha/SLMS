package services;

import models.User;
import enums.UserType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class UserManager {
    
    private Map<String, User> users;  // userId -> User
    private int userCounter;
    
    public UserManager() {
        this.users = new HashMap<>();
        this.userCounter = 1000;
    }
    
    // Add a new user
    public boolean addUser(String name, String email, String contactNumber, UserType membershipType) {
        // Check if email already exists
        for (User user : users.values()) {
            if (user.getEmail().equalsIgnoreCase(email)) {
                System.out.println("✗ User with this email already exists!");
                return false;
            }
        }
        
        String userId = "U" + (++userCounter);
        User user = new User(userId, name, email, contactNumber, membershipType);
        users.put(userId, user);
        System.out.println("✓ User added successfully! User ID: " + userId);
        return true;
    }
    
    // Update user details
    public boolean updateUser(String userId, String name, String email, String contactNumber, UserType membershipType) {
        User user = users.get(userId);
        if (user == null) {
            System.out.println("✗ User not found with ID: " + userId);
            return false;
        }
        
        if (name != null && !name.isEmpty()) user.setName(name);
        if (email != null && !email.isEmpty()) user.setEmail(email);
        if (contactNumber != null && !contactNumber.isEmpty()) user.setContactNumber(contactNumber);
        if (membershipType != null) user.setMembershipType(membershipType);
        
        System.out.println("✓ User updated successfully!");
        return true;
    }
    
    // Remove a user
    public boolean removeUser(String userId) {
        User user = users.get(userId);
        if (user == null) {
            System.out.println("✗ User not found with ID: " + userId);
            return false;
        }
        
        // Check if user has borrowed books
        if (!user.getCurrentBorrowedBooks().isEmpty()) {
            System.out.println("✗ Cannot remove: User has borrowed books!");
            return false;
        }
        
        // Check if user has unpaid fines
        if (user.getTotalFines() > 0) {
            System.out.println("✗ Cannot remove: User has unpaid fines of LKR " + user.getTotalFines());
            return false;
        }
        
        users.remove(userId);
        System.out.println("✓ User removed successfully!");
        return true;
    }
    
    // Search users by name
    public List<User> searchUsersByName(String name) {
        return users.values().stream()
                .filter(user -> user.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }
    
    // Search users by email
    public User searchUserByEmail(String email) {
        return users.values().stream()
                .filter(user -> user.getEmail().equalsIgnoreCase(email))
                .findFirst()
                .orElse(null);
    }
    
    // Get users by membership type
    public List<User> getUsersByType(UserType type) {
        return users.values().stream()
                .filter(user -> user.getMembershipType() == type)
                .collect(Collectors.toList());
    }
    
    // Get user by ID
    public User getUser(String userId) {
        return users.get(userId);
    }
    
    // Get all users
    public List<User> getAllUsers() {
        return new ArrayList<>(users.values());
    }
    
    // Get active borrowers (users with borrowed books)
    public List<User> getActiveBorrowers() {
        return users.values().stream()
                .filter(user -> !user.getCurrentBorrowedBooks().isEmpty())
                .collect(Collectors.toList());
    }
    
    // Get users with fines
    public List<User> getUsersWithFines() {
        return users.values().stream()
                .filter(user -> user.getTotalFines() > 0)
                .collect(Collectors.toList());
    }
    
    // Get top borrowers (by number of books borrowed)
    public List<User> getTopBorrowers(int limit) {
        return users.values().stream()
                .sorted((u1, u2) -> Integer.compare(
                    u2.getBorrowedBooksHistory().size(),
                    u1.getBorrowedBooksHistory().size()
                ))
                .limit(limit)
                .collect(Collectors.toList());
    }
    
    // Display all users
    public void displayAllUsers() {
        if (users.isEmpty()) {
            System.out.println("No users registered.");
            return;
        }
        
        System.out.println("\n========== ALL USERS ==========");
        for (User user : users.values()) {
            System.out.println("\n" + user.toString());
            System.out.println("-----------------------------------");
        }
        System.out.println("Total Users: " + users.size());
    }
    
    // Get total user count
    public int getTotalUserCount() {
        return users.size();
    }
}
