package utils;

import services.LibraryService;
import services.LibraryManager;
import services.UserManager;
import enums.Category;
import enums.UserType;
import enums.BookState;
import models.Book;
import models.User;
import models.Transaction;
import patterns.builder.BookBuilder;
import java.time.LocalDate;
import java.io.PrintStream;

public class SampleDataLoader {
    
    public static void loadSampleData(LibraryService libraryService) {
        
        // Suppress output temporarily
        PrintStream originalOut = System.out;
        PrintStream dummyStream = new PrintStream(new java.io.OutputStream() {
            public void write(int b) {}
        });
        System.setOut(dummyStream);
        
        LibraryManager libManager = libraryService.getLibraryManager();
        UserManager userManager = libraryService.getUserManager();
        
        // ========== ADD USERS ==========
        libraryService.registerUser("Sarah Miller", "sarah@university.edu", "0771234567", UserType.STUDENT);
        libraryService.registerUser("Dr. James Wilson", "james@university.edu", "0772345678", UserType.FACULTY);
        libraryService.registerUser("Mike Chen", "mike@gmail.com", "0773456789", UserType.GUEST);
        
        // ========== ADD BOOKS ==========
        
        libManager.addBookWithBuilder(new BookBuilder("B1001", "Python Basics", 
                                     "John Smith", Category.TECHNOLOGY, "9780134685991")
            .withPublisher("Tech Books")
            .withPublicationYear(2022)
            .withPageCount(320)
            .withLanguage("English")
            .withAverageRating(4.5));
        
        libManager.addBookWithBuilder(new BookBuilder("B1002", "Ocean Mysteries", 
                                     "Emma Davis", Category.SCIENCE, "9780321573513")
            .withPublisher("Science Press")
            .withPublicationYear(2021)
            .withPageCount(280)
            .withLanguage("English")
            .withAverageRating(4.3));
        
        libManager.addBookWithBuilder(new BookBuilder("B1003", "Mystery Island", 
                                     "Robert Brown", Category.FICTION, "9780743273565")
            .withPublisher("Fiction House")
            .withPublicationYear(2020)
            .withPageCount(350)
            .withLanguage("English")
            .withAverageRating(4.7));
        
        libManager.addBookWithBuilder(new BookBuilder("B1004", "World History", 
                                     "Lisa Anderson", Category.HISTORY, "9780553380163")
            .withPublisher("History Books")
            .withPublicationYear(2019)
            .withPageCount(420)
            .withLanguage("English")
            .withAverageRating(4.6));
        
        // ========== CREATE SAMPLE TRANSACTIONS ==========
        
        User sarah = userManager.getUser("U1001");
        User drJames = userManager.getUser("U1002");
        User mike = userManager.getUser("U1003");
        
        Book book3 = libManager.getBook("B1003");
        Book book4 = libManager.getBook("B1004");
        
        // Transaction 1: Sarah borrowed Mystery Island 5 days ago
        String borrowDate1 = LocalDate.now().minusDays(5).toString();
        String dueDate1 = LocalDate.now().plusDays(9).toString();
        
        Transaction trans1 = new Transaction("U1001", "B1003", borrowDate1, dueDate1, "BORROW");
        libManager.addTransaction(trans1);
        
        book3.setState(BookState.BORROWED);
        book3.setCurrentBorrowerId("U1001");
        book3.setDueDate(dueDate1);
        book3.addToBorrowedHistory("U1001");
        sarah.addCurrentBorrowedBook("B1003");
        sarah.addToBorrowedHistory("B1003");
        
        // Transaction 2: Dr. James borrowed & returned World History
        String borrowDate2 = LocalDate.now().minusDays(30).toString();
        String dueDate2 = LocalDate.now().minusDays(0).toString();
        String returnDate2 = LocalDate.now().minusDays(10).toString();
        
        Transaction trans2 = new Transaction("U1002", "B1004", borrowDate2, dueDate2, "BORROW");
        trans2.setReturnDate(returnDate2);
        trans2.setFineAmount(0.0);
        libManager.addTransaction(trans2);
        
        book4.addToBorrowedHistory("U1002");
        drJames.addToBorrowedHistory("B1004");
        
        // Transaction 3: Mike borrowed & returned with overdue
        String borrowDate3 = LocalDate.now().minusDays(35).toString();
        String dueDate3 = LocalDate.now().minusDays(28).toString();
        String returnDate3 = LocalDate.now().minusDays(23).toString();
        
        Transaction trans3 = new Transaction("U1003", "B1004", borrowDate3, dueDate3, "BORROW");
        trans3.setReturnDate(returnDate3);
        trans3.setFineAmount(500.0);
        libManager.addTransaction(trans3);
        
        mike.addFine(500.0);
        mike.addToBorrowedHistory("B1004");
        
        // Restore output
        System.setOut(originalOut);
        System.out.println("✓ Sample data loaded!");
    }
}