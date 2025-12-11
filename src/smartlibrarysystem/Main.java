package smartlibrarysystem;

import services.LibraryService;
import models.Book;
import models.User;
import enums.Category;
import enums.UserType;
import enums.BookState;
import patterns.builder.BookBuilder;
import patterns.decorator.*;
import utils.InputValidator;
import utils.DisplayFormatter;
import utils.SampleDataLoader;
import java.util.Scanner;
import java.util.List;

public class Main {
    
    private static LibraryService libraryService;
    private static Scanner scanner;
    
    public static void main(String[] args) {
        libraryService = new LibraryService();
        scanner = new Scanner(System.in);
        
        displayWelcome();
        loadSampleDataPrompt();
        
        boolean exit = false;
        while (!exit) {
            displayMainMenu();
            String choice = scanner.nextLine().trim();
            
            switch (choice) {
                case "1":
                    userManagementMenu();
                    break;
                case "2":
                    bookManagementMenu();
                    break;
                case "3":
                    borrowBooksMenu();
                    break;
                case "4":
                    returningMenu();
                    break;
                case "5":
                    reservationMenu();
                    break;
                case "6":
                    reportsMenu();
                    break;
                case "7":
                    notificationsMenu();
                    break;
                case "8":
                    featuredBooksMenu();
                    break;
                case "9":
                    commandHistoryMenu();
                    break;
                case "0":
                    exit = true;
                    displayGoodbye();
                    break;
                default:
                    DisplayFormatter.printError("Invalid choice! Please enter 0-9.");
            }
        }
        
        scanner.close();
    }
    
    private static void displayWelcome() {
        DisplayFormatter.clearScreen();
        System.out.println("\n================================================================");
        System.out.println("              SMART LIBRARY MANAGEMENT SYSTEM               ");
        System.out.println("                Modern Digital Library Solution             ");
        System.out.println("================================================================");
    }
    
    private static void displayMainMenu() {
        System.out.println("\n================================================================");
        System.out.println("                        MAIN MENU                           ");
        System.out.println("================================================================");
        System.out.println("");
        System.out.println("  [1] User Management                                       ");
        System.out.println("  [2] Book Management                                       ");
        System.out.println("  [3] Borrow Books                                          ");
        System.out.println("  [4] Return Books                                          ");
        System.out.println("  [5] Reservations                                          ");
        System.out.println("  [6] Reports & Analytics                                   ");
        System.out.println("  [7] Notifications                                         ");
        System.out.println("  [8] Featured Books                                        ");
        System.out.println("  [9] Command History                                       ");
        System.out.println("  [0] Exit System                                           ");
        System.out.println("");
        System.out.println("================================================================");
        System.out.print("Enter your choice: ");
    }
    
    private static void displayGoodbye() {
        System.out.println("\n================================================================");
        System.out.println("           Thank you for using SLMS!                        ");
        System.out.println("                Have a great day!                           ");
        System.out.println("================================================================\n");
    }
    
    private static void loadSampleDataPrompt() {
        System.out.print("\nLoad sample data? (y/n): ");
        String choice = scanner.nextLine().trim().toLowerCase();
        
        if (choice.equals("y")) {
            SampleDataLoader.loadSampleData(libraryService);
        }
    }
    
    // ========== USER MANAGEMENT ==========
    
    private static void userManagementMenu() {
        boolean back = false;
        
        while (!back) {
            System.out.println("\n================================================================");
            System.out.println("                    USER MANAGEMENT                         ");
            System.out.println("================================================================");
            System.out.println("  [1] Add New User                                          ");
            System.out.println("  [2] View All Users                                        ");
            System.out.println("  [3] Search User                                           ");
            System.out.println("  [4] View User Details                                     ");
            System.out.println("  [5] Update User                                           ");
            System.out.println("  [6] Remove User                                           ");
            System.out.println("  [0] Back to Main Menu                                     ");
            System.out.println("================================================================");
            System.out.print("Enter your choice: ");
            
            String choice = scanner.nextLine().trim();
            
            switch (choice) {
                case "1":
                    addNewUser();
                    break;
                case "2":
                    viewAllUsers();
                    break;
                case "3":
                    searchUser();
                    break;
                case "4":
                    viewUserDetails();
                    break;
                case "5":
                    updateUser();
                    break;
                case "6":
                    removeUser();
                    break;
                case "0":
                    back = true;
                    break;
                default:
                    DisplayFormatter.printError("Invalid choice!");
            }
            
            if (!back && !choice.equals("2")) {
                DisplayFormatter.pressEnterToContinue(scanner);
            }
        }
    }
    
    private static void addNewUser() {
        DisplayFormatter.printSubHeader("Add New User");
        
        System.out.print("Enter name: ");
        String name = scanner.nextLine().trim();
        
        if (!InputValidator.isValidString(name)) {
            DisplayFormatter.printError("Invalid name!");
            return;
        }
        
        System.out.print("Enter email: ");
        String email = scanner.nextLine().trim();
        
        if (!InputValidator.isValidEmail(email)) {
            DisplayFormatter.printError("Invalid email format!");
            return;
        }
        
        System.out.print("Enter contact number (10 digits): ");
        String contact = scanner.nextLine().trim();
        
        if (!InputValidator.isValidPhoneNumber(contact)) {
            DisplayFormatter.printError("Invalid phone number! Must be 10 digits.");
            return;
        }
        
        System.out.println("\nSelect membership type:");
        System.out.println("  [1] STUDENT");
        System.out.println("  [2] FACULTY");
        System.out.println("  [3] GUEST");
        System.out.print("Enter choice: ");
        String typeChoice = scanner.nextLine().trim();
        
        UserType userType;
        switch (typeChoice) {
            case "1":
                userType = UserType.STUDENT;
                break;
            case "2":
                userType = UserType.FACULTY;
                break;
            case "3":
                userType = UserType.GUEST;
                break;
            default:
                DisplayFormatter.printError("Invalid membership type!");
                return;
        }
        
        libraryService.registerUser(name, email, contact, userType);
    }
    
    private static void viewAllUsers() {
        DisplayFormatter.printSubHeader("All Users");
        List<User> users = libraryService.getAllUsers();
        
        DisplayFormatter.displayUserList(users, 
            libraryService.getLibraryManager().getAllTransactions(),
            libraryService.getLibraryManager());
        
        DisplayFormatter.pressEnterToContinue(scanner);
    }
    
    private static void searchUser() {
        DisplayFormatter.printSubHeader("Search User");
        System.out.print("Enter user name: ");
        String name = scanner.nextLine().trim();
        
        List<User> users = libraryService.searchUsersByName(name);
        
        DisplayFormatter.displayUserList(users,
            libraryService.getLibraryManager().getAllTransactions(),
            libraryService.getLibraryManager());
    }
    
    private static void viewUserDetails() {
        DisplayFormatter.printSubHeader("View User Details");
        System.out.print("Enter User ID: ");
        String userId = scanner.nextLine().trim();
        
        User user = libraryService.getUser(userId);
        
        DisplayFormatter.displayUserDetails(user, 
            libraryService.getLibraryManager().getAllTransactions(),
            libraryService.getLibraryManager());
    }
    
    private static void updateUser() {
        DisplayFormatter.printSubHeader("Update User");
        System.out.print("Enter User ID: ");
        String userId = scanner.nextLine().trim();
        
        User user = libraryService.getUser(userId);
        if (user == null) {
            DisplayFormatter.printError("User not found!");
            return;
        }
        
        DisplayFormatter.displayUserDetails(user, 
            libraryService.getLibraryManager().getAllTransactions(),
            libraryService.getLibraryManager());
        
        System.out.println("\nLeave fields blank to keep current values.");
        
        System.out.print("New name: ");
        String name = scanner.nextLine().trim();
        
        System.out.print("New email: ");
        String email = scanner.nextLine().trim();
        
        System.out.print("New contact: ");
        String contact = scanner.nextLine().trim();
        
        System.out.print("New membership type (STUDENT/FACULTY/GUEST) or blank: ");
        String typeStr = scanner.nextLine().trim();
        UserType userType = typeStr.isEmpty() ? null : InputValidator.parseUserType(typeStr);
        
        libraryService.updateUser(userId, 
            name.isEmpty() ? null : name,
            email.isEmpty() ? null : email,
            contact.isEmpty() ? null : contact,
            userType);
    }
    
    private static void removeUser() {
        DisplayFormatter.printSubHeader("Remove User");
        System.out.print("Enter User ID: ");
        String userId = scanner.nextLine().trim();
        
        User user = libraryService.getUser(userId);
        if (user == null) {
            DisplayFormatter.printError("User not found!");
            return;
        }
        
        DisplayFormatter.displayUserDetails(user, 
            libraryService.getLibraryManager().getAllTransactions(),
            libraryService.getLibraryManager());
        
        System.out.print("\nAre you sure? (y/n): ");
        String confirm = scanner.nextLine().trim().toLowerCase();
        
        if (confirm.equals("y")) {
            libraryService.removeUser(userId);
        } else {
            System.out.println("Operation cancelled.");
        }
    }
    
    // ========== BOOK MANAGEMENT ==========
    
    private static void bookManagementMenu() {
        boolean back = false;
        
        while (!back) {
            System.out.println("\n================================================================");
            System.out.println("                    BOOK MANAGEMENT                         ");
            System.out.println("================================================================");
            System.out.println("  [1] Add New Book                                          ");
            System.out.println("  [2] Add Book with Metadata (Builder Pattern)              ");
            System.out.println("  [3] View All Books                                        ");
            System.out.println("  [4] View Available Books                                  ");
            System.out.println("  [5] Search Books                                          ");
            System.out.println("  [6] View Book Details                                     ");
            System.out.println("  [7] Update Book                                           ");
            System.out.println("  [8] Remove Book                                           ");
            System.out.println("  [0] Back to Main Menu                                     ");
            System.out.println("================================================================");
            System.out.print("Enter your choice: ");
            
            String choice = scanner.nextLine().trim();
            
            switch (choice) {
                case "1":
                    addNewBook();
                    break;
                case "2":
                    addBookWithMetadata();
                    break;
                case "3":
                    viewAllBooks();
                    break;
                case "4":
                    viewAvailableBooks();
                    break;
                case "5":
                    searchBooks();
                    break;
                case "6":
                    viewBookDetails();
                    break;
                case "7":
                    updateBook();
                    break;
                case "8":
                    removeBook();
                    break;
                case "0":
                    back = true;
                    break;
                default:
                    DisplayFormatter.printError("Invalid choice!");
            }
            
            if (!back && !choice.equals("3") && !choice.equals("4")) {
                DisplayFormatter.pressEnterToContinue(scanner);
            }
        }
    }
    
    private static void addNewBook() {
        DisplayFormatter.printSubHeader("Add New Book");
        
        System.out.print("Enter title: ");
        String title = scanner.nextLine().trim();
        
        System.out.print("Enter author: ");
        String author = scanner.nextLine().trim();
        
        System.out.print("Enter ISBN: ");
        String isbn = scanner.nextLine().trim();
        
        if (!InputValidator.isValidISBN(isbn)) {
            DisplayFormatter.printError("Invalid ISBN! Must be 10 or 13 digits.");
            return;
        }
        
        System.out.println("\nSelect category:");
        Category[] categories = Category.values();
        for (int i = 0; i < categories.length; i++) {
            System.out.println("  [" + (i + 1) + "] " + categories[i]);
        }
        System.out.print("Enter choice: ");
        String catChoice = scanner.nextLine().trim();
        
        try {
            int catIndex = Integer.parseInt(catChoice) - 1;
            if (catIndex < 0 || catIndex >= categories.length) {
                DisplayFormatter.printError("Invalid category!");
                return;
            }
            
            Category category = categories[catIndex];
            libraryService.getLibraryManager().addBook(title, author, category, isbn);
            
        } catch (NumberFormatException e) {
            DisplayFormatter.printError("Invalid input!");
        }
    }
    
    private static void addBookWithMetadata() {
        DisplayFormatter.printSubHeader("Add Book with Metadata (Builder Pattern)");
        
        System.out.print("Enter Book ID: ");
        String bookId = scanner.nextLine().trim();
        
        System.out.print("Enter title: ");
        String title = scanner.nextLine().trim();
        
        System.out.print("Enter author: ");
        String author = scanner.nextLine().trim();
        
        System.out.print("Enter ISBN: ");
        String isbn = scanner.nextLine().trim();
        
        System.out.println("\nSelect category:");
        Category[] categories = Category.values();
        for (int i = 0; i < categories.length; i++) {
            System.out.println("  [" + (i + 1) + "] " + categories[i]);
        }
        System.out.print("Enter choice: ");
        String catChoice = scanner.nextLine().trim();
        
        try {
            int catIndex = Integer.parseInt(catChoice) - 1;
            Category category = categories[catIndex];
            
            BookBuilder builder = new BookBuilder(bookId, title, author, category, isbn);
            
            System.out.print("Enter publisher (or press Enter to skip): ");
            String publisher = scanner.nextLine().trim();
            if (!publisher.isEmpty()) {
                builder.withPublisher(publisher);
            }
            
            System.out.print("Enter publication year (or press Enter to skip): ");
            String yearStr = scanner.nextLine().trim();
            if (!yearStr.isEmpty()) {
                try {
                    int year = Integer.parseInt(yearStr);
                    builder.withPublicationYear(year);
                } catch (NumberFormatException e) {
                }
            }
            
            System.out.print("Enter page count (or press Enter to skip): ");
            String pagesStr = scanner.nextLine().trim();
            if (!pagesStr.isEmpty()) {
                try {
                    int pages = Integer.parseInt(pagesStr);
                    builder.withPageCount(pages);
                } catch (NumberFormatException e) {
                }
            }
            
            System.out.print("Enter description (or press Enter to skip): ");
            String description = scanner.nextLine().trim();
            if (!description.isEmpty()) {
                builder.withDescription(description);
            }
            
            System.out.print("Enter rating (0-5, or press Enter to skip): ");
            String ratingStr = scanner.nextLine().trim();
            if (!ratingStr.isEmpty()) {
                try {
                    double rating = Double.parseDouble(ratingStr);
                    builder.withAverageRating(rating);
                } catch (NumberFormatException e) {
                }
            }
            
            builder.withLanguage("English");
            
            libraryService.getLibraryManager().addBookWithBuilder(builder);
            
        } catch (Exception e) {
            DisplayFormatter.printError("Error adding book: " + e.getMessage());
        }
    }
    
    private static void viewAllBooks() {
        DisplayFormatter.printSubHeader("All Books");
        List<Book> books = libraryService.getAllBooks();
        
        DisplayFormatter.displayBookList(books,
            libraryService.getLibraryManager().getAllTransactions(),
            libraryService.getUserManager());
        
        DisplayFormatter.pressEnterToContinue(scanner);
    }
    
    private static void viewAvailableBooks() {
        DisplayFormatter.printSubHeader("Available Books");
        List<Book> books = libraryService.getAvailableBooks();
        
        DisplayFormatter.displayBookList(books,
            libraryService.getLibraryManager().getAllTransactions(),
            libraryService.getUserManager());
        
        DisplayFormatter.pressEnterToContinue(scanner);
    }
    
    private static void searchBooks() {
        DisplayFormatter.printSubHeader("Search Books");
        System.out.println("  [1] Search by Title");
        System.out.println("  [2] Search by Author");
        System.out.print("Enter choice: ");
        String choice = scanner.nextLine().trim();
        
        List<Book> books = null;
        
        if (choice.equals("1")) {
            System.out.print("Enter title: ");
            String title = scanner.nextLine().trim();
            books = libraryService.searchBooksByTitle(title);
        } else if (choice.equals("2")) {
            System.out.print("Enter author: ");
            String author = scanner.nextLine().trim();
            books = libraryService.searchBooksByAuthor(author);
        }
        
        if (books != null) {
            DisplayFormatter.displayBookList(books,
                libraryService.getLibraryManager().getAllTransactions(),
                libraryService.getUserManager());
        }
    }
    
    private static void viewBookDetails() {
        DisplayFormatter.printSubHeader("View Book Details");
        System.out.print("Enter Book ID: ");
        String bookId = scanner.nextLine().trim();
        
        Book book = libraryService.getBook(bookId);
        
        DisplayFormatter.displayBookDetails(book,
            libraryService.getLibraryManager().getAllTransactions(),
            libraryService.getUserManager());
    }
    
    private static void updateBook() {
        DisplayFormatter.printSubHeader("Update Book");
        System.out.print("Enter Book ID: ");
        String bookId = scanner.nextLine().trim();
        
        Book book = libraryService.getBook(bookId);
        if (book == null) {
            DisplayFormatter.printError("Book not found!");
            return;
        }
        
        DisplayFormatter.displayBookDetails(book,
            libraryService.getLibraryManager().getAllTransactions(),
            libraryService.getUserManager());
        
        System.out.println("\nLeave fields blank to keep current values.");
        
        System.out.print("New title: ");
        String title = scanner.nextLine().trim();
        
        System.out.print("New author: ");
        String author = scanner.nextLine().trim();
        
        System.out.print("New ISBN: ");
        String isbn = scanner.nextLine().trim();
        
        libraryService.updateBook(bookId,
            title.isEmpty() ? null : title,
            author.isEmpty() ? null : author,
            null,
            isbn.isEmpty() ? null : isbn);
    }
    
    private static void removeBook() {
        DisplayFormatter.printSubHeader("Remove Book");
        System.out.print("Enter Book ID: ");
        String bookId = scanner.nextLine().trim();
        
        Book book = libraryService.getBook(bookId);
        if (book == null) {
            DisplayFormatter.printError("Book not found!");
            return;
        }
        
        DisplayFormatter.displayBookDetails(book,
            libraryService.getLibraryManager().getAllTransactions(),
            libraryService.getUserManager());
        
        System.out.print("\nAre you sure? (y/n): ");
        String confirm = scanner.nextLine().trim().toLowerCase();
        
        if (confirm.equals("y")) {
            libraryService.removeBook(bookId);
        } else {
            System.out.println("Operation cancelled.");
        }
    }
    
    // ========== BORROW BOOKS ==========
    
    private static void borrowBooksMenu() {
        boolean back = false;
        
        while (!back) {
            System.out.println("\n================================================================");
            System.out.println("                      BORROW BOOKS                          ");
            System.out.println("================================================================");
            System.out.println("  [1] Borrow a Book                                         ");
            System.out.println("  [2] List Borrowed Books                                   ");
            System.out.println("  [0] Back to Main Menu                                     ");
            System.out.println("================================================================");
            System.out.print("Enter your choice: ");
            
            String choice = scanner.nextLine().trim();
            
            switch (choice) {
                case "1":
                    borrowBook();
                    break;
                case "2":
                    listBorrowedBooks();
                    break;
                case "0":
                    back = true;
                    break;
                default:
                    DisplayFormatter.printError("Invalid choice!");
            }
            
            if (!back && !choice.equals("2")) {
                DisplayFormatter.pressEnterToContinue(scanner);
            }
        }
    }
    
    private static void borrowBook() {
        DisplayFormatter.printSubHeader("Borrow Book");
        
        System.out.print("Enter User ID: ");
        String userId = scanner.nextLine().trim();
        
        User user = libraryService.getUser(userId);
        if (user == null) {
            DisplayFormatter.printError("User not found!");
            return;
        }
        
        DisplayFormatter.displayUserMinimal(user);
        
        System.out.print("\nEnter Book ID: ");
        String bookId = scanner.nextLine().trim();
        
        Book book = libraryService.getBook(bookId);
        if (book == null) {
            DisplayFormatter.printError("Book not found!");
            return;
        }
        
        DisplayFormatter.displayBookMinimal(book);
        
        if (book.getState() != BookState.AVAILABLE) {
            DisplayFormatter.printWarning("Currently unavailable. Reserve this book to be notified upon its return.");
            return;
        }
        
        System.out.print("\nEnter borrow date (YYYY-MM-DD) or press Enter for today: ");
        String borrowDate = scanner.nextLine().trim();
        
        if (borrowDate.isEmpty()) {
            borrowDate = java.time.LocalDate.now().toString();
        }
        
        try {
            java.time.LocalDate.parse(borrowDate);
        } catch (Exception e) {
            DisplayFormatter.printError("Invalid date format! Use YYYY-MM-DD");
            return;
        }
        
        System.out.print("\nConfirm borrow with date " + borrowDate + "? (y/n): ");
        String confirm = scanner.nextLine().trim().toLowerCase();
        
        if (confirm.equals("y")) {
            libraryService.borrowBook(userId, bookId, borrowDate);
        } else {
            System.out.println("Operation cancelled.");
        }
    }
    
    private static void listBorrowedBooks() {
        DisplayFormatter.printSubHeader("Currently Borrowed Books");
        DisplayFormatter.displayBorrowedBooks(
            libraryService.getAllBooks(),
            libraryService.getLibraryManager().getAllTransactions(),
            libraryService.getUserManager()
        );
        DisplayFormatter.pressEnterToContinue(scanner);
    }
    
    // ========== RETURN BOOKS ==========
    
    private static void returningMenu() {
        DisplayFormatter.printSubHeader("Return Book");
        
        System.out.print("Enter User ID: ");
        String userId = scanner.nextLine().trim();
        
        User user = libraryService.getUser(userId);
        if (user == null) {
            DisplayFormatter.printError("User not found!");
            DisplayFormatter.pressEnterToContinue(scanner);
            return;
        }
        
        if (user.getCurrentBorrowedBooks().isEmpty()) {
            DisplayFormatter.printInfo("This user has no borrowed books.");
            DisplayFormatter.pressEnterToContinue(scanner);
            return;
        }
        
        DisplayFormatter.displayUserDetails(user,
            libraryService.getLibraryManager().getAllTransactions(),
            libraryService.getLibraryManager());
        
        System.out.print("\nEnter Book ID to return: ");
        String bookId = scanner.nextLine().trim();
        
        System.out.print("Confirm return? (y/n): ");
        String confirm = scanner.nextLine().trim().toLowerCase();
        
        if (confirm.equals("y")) {
            libraryService.returnBook(userId, bookId);
        } else {
            System.out.println("Operation cancelled.");
        }
        
        DisplayFormatter.pressEnterToContinue(scanner);
    }
    
    // ========== RESERVATIONS ==========
    
    private static void reservationMenu() {
        boolean back = false;
        
        while (!back) {
            System.out.println("\n================================================================");
            System.out.println("                      RESERVATIONS                          ");
            System.out.println("================================================================");
            System.out.println("  [1] Reserve a Book                                        ");
            System.out.println("  [2] Cancel Reservation                                    ");
            System.out.println("  [3] List Reserved Books                                   ");
            System.out.println("  [0] Back to Main Menu                                     ");
            System.out.println("================================================================");
            System.out.print("Enter your choice: ");
            
            String choice = scanner.nextLine().trim();
            
            switch (choice) {
                case "1":
                    reserveBook();
                    break;
                case "2":
                    cancelReservation();
                    break;
                case "3":
                    listReservedBooks();
                    break;
                case "0":
                    back = true;
                    break;
                default:
                    DisplayFormatter.printError("Invalid choice!");
            }
            
            if (!back && !choice.equals("3")) {
                DisplayFormatter.pressEnterToContinue(scanner);
            }
        }
    }
    
    private static void reserveBook() {
        DisplayFormatter.printSubHeader("Reserve Book");
        
        System.out.print("Enter User ID: ");
        String userId = scanner.nextLine().trim();
        
        System.out.print("Enter Book ID: ");
        String bookId = scanner.nextLine().trim();
        
        libraryService.reserveBook(userId, bookId);
    }
    
    private static void cancelReservation() {
        DisplayFormatter.printSubHeader("Cancel Reservation");
        
        System.out.print("Enter User ID: ");
        String userId = scanner.nextLine().trim();
        
        System.out.print("Enter Book ID: ");
        String bookId = scanner.nextLine().trim();
        
        libraryService.cancelReservation(userId, bookId);
    }
    
    private static void listReservedBooks() {
        DisplayFormatter.printSubHeader("Currently Reserved Books");
        DisplayFormatter.displayReservedBooks(
            libraryService.getAllBooks(),
            libraryService.getUserManager()
        );
        DisplayFormatter.pressEnterToContinue(scanner);
    }
    
    // ========== REPORTS ==========
    
    private static void reportsMenu() {
        boolean back = false;
        
        while (!back) {
            System.out.println("\n================================================================");
            System.out.println("                  REPORTS & ANALYTICS                       ");
            System.out.println("================================================================");
            System.out.println("  [1] Most Borrowed Books                                   ");
            System.out.println("  [2] Active Borrowers                                      ");
            System.out.println("  [3] Overdue Books                                         ");
            System.out.println("  [0] Back to Main Menu                                     ");
            System.out.println("================================================================");
            System.out.print("Enter your choice: ");
            
            String choice = scanner.nextLine().trim();
            
            switch (choice) {
                case "1":
                    libraryService.generateMostBorrowedBooksReport(10);
                    DisplayFormatter.pressEnterToContinue(scanner);
                    break;
                case "2":
                    libraryService.generateActiveBorrowersReport();
                    DisplayFormatter.pressEnterToContinue(scanner);
                    break;
                case "3":
                    libraryService.generateOverdueBooksReport();
                    DisplayFormatter.pressEnterToContinue(scanner);
                    break;
                case "0":
                    back = true;
                    break;
                default:
                    DisplayFormatter.printError("Invalid choice!");
            }
        }
    }
    
    // ========== NOTIFICATIONS ==========
    
    private static void notificationsMenu() {
        boolean back = false;
        
        while (!back) {
            System.out.println("\n================================================================");
            System.out.println("                     NOTIFICATIONS                          ");
            System.out.println("================================================================");
            System.out.println("  [1] Send Overdue Notifications                            ");
            System.out.println("  [2] Send Due Date Reminders                               ");
            System.out.println("  [0] Back to Main Menu                                     ");
            System.out.println("================================================================");
            System.out.print("Enter your choice: ");
            
            String choice = scanner.nextLine().trim();
            
            switch (choice) {
                case "1":
                    libraryService.sendOverdueNotifications();
                    DisplayFormatter.pressEnterToContinue(scanner);
                    break;
                case "2":
                    libraryService.sendDueDateReminders();
                    DisplayFormatter.pressEnterToContinue(scanner);
                    break;
                case "0":
                    back = true;
                    break;
                default:
                    DisplayFormatter.printError("Invalid choice!");
            }
        }
    }
    
    // ========== FEATURED BOOKS (DECORATOR PATTERN) ==========
    
    private static void featuredBooksMenu() {
        DisplayFormatter.printSubHeader("Featured Books - Decorator Pattern");
        
        // Step 1: Get Book ID
        System.out.print("Enter Book ID: ");
        String bookId = scanner.nextLine().trim();
        
        Book book = libraryService.getBook(bookId);
        if (book == null) {
            DisplayFormatter.printError("Book not found!");
            DisplayFormatter.pressEnterToContinue(scanner);
            return;
        }
        
        // Show minimal book info
        System.out.println("\nBook: " + book.getTitle() + " by " + book.getAuthor());
        
        // Step 2: Choose decorator type
        System.out.println("\n================================================================");
        System.out.println("              SELECT DECORATOR TYPE                         ");
        System.out.println("================================================================");
        System.out.println("  [1] Featured Book                                         ");
        System.out.println("  [2] Bestseller Book                                       ");
        System.out.println("  [3] New Arrival Book                                      ");
        System.out.println("  [4] Recommended Book                                      ");
        System.out.println("  [5] Special Edition Book                                  ");
        System.out.println("  [6] Multiple Decorators                                   ");
        System.out.println("  [0] Cancel                                                ");
        System.out.println("================================================================");
        System.out.print("Enter your choice: ");
        
        String choice = scanner.nextLine().trim();
        
        BookComponent decoratedBook = null;
        
        switch (choice) {
            case "1":
                decoratedBook = libraryService.decorateBookAsFeatured(book);
                break;
            case "2":
                System.out.print("Enter copies sold (default 10000): ");
                String copiesStr = scanner.nextLine().trim();
                int copies = copiesStr.isEmpty() ? 10000 : Integer.parseInt(copiesStr);
                decoratedBook = libraryService.decorateBookAsBestseller(book, copies);
                break;
            case "3":
                decoratedBook = libraryService.decorateBookAsNewArrival(book);
                break;
            case "4":
                System.out.print("Enter recommendation reason (or press Enter for default): ");
                String reason = scanner.nextLine().trim();
                if (reason.isEmpty()) {
                    decoratedBook = new RecommendedBookDecorator(new ConcreteBook(book));
                } else {
                    decoratedBook = libraryService.decorateBookAsRecommended(book, reason);
                }
                break;
            case "5":
                System.out.print("Enter edition details (or press Enter for default): ");
                String details = scanner.nextLine().trim();
                if (details.isEmpty()) {
                    decoratedBook = new SpecialEditionDecorator(new ConcreteBook(book));
                } else {
                    decoratedBook = libraryService.decorateBookAsSpecialEdition(book, details);
                }
                break;
            case "6":
                System.out.print("Mark as Featured? (y/n): ");
                boolean featured = scanner.nextLine().trim().equalsIgnoreCase("y");
                System.out.print("Mark as Bestseller? (y/n): ");
                boolean bestseller = scanner.nextLine().trim().equalsIgnoreCase("y");
                decoratedBook = libraryService.decorateBookMultiple(book, featured, bestseller);
                break;
            case "0":
                System.out.println("Cancelled.");
                DisplayFormatter.pressEnterToContinue(scanner);
                return;
            default:
                DisplayFormatter.printError("Invalid choice!");
                DisplayFormatter.pressEnterToContinue(scanner);
                return;
        }
        
        // Step 3: Display decorated book
        if (decoratedBook != null) {
            System.out.println("\n" + decoratedBook.getDisplayInfo());
            System.out.println("\nPriority Score: " + decoratedBook.getPriorityScore());
        }
        
        DisplayFormatter.pressEnterToContinue(scanner);
    }
    
    // ========== COMMAND HISTORY ==========
    
    private static void commandHistoryMenu() {
        boolean back = false;
        
        while (!back) {
            System.out.println("\n================================================================");
            System.out.println("                    COMMAND HISTORY                         ");
            System.out.println("================================================================");
            System.out.println("  [1] View Command History                                  ");
            System.out.println("  [2] Undo Last Command                                     ");
            System.out.println("  [0] Back to Main Menu                                     ");
            System.out.println("================================================================");
            System.out.print("Enter your choice: ");
            
            String choice = scanner.nextLine().trim();
            
            switch (choice) {
                case "1":
                    libraryService.displayCommandHistory();
                    DisplayFormatter.pressEnterToContinue(scanner);
                    break;
                case "2":
                    libraryService.undoLastCommand();
                    DisplayFormatter.pressEnterToContinue(scanner);
                    break;
                case "0":
                    back = true;
                    break;
                default:
                    DisplayFormatter.printError("Invalid choice!");
            }
        }
    }
}