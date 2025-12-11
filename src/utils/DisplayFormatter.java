package utils;

import models.Book;
import models.User;
import models.Transaction;
import services.LibraryManager;
import services.UserManager;
import java.util.List;

public class DisplayFormatter {
    
    public static void printHeader(String title) {
        System.out.println("\n════════════════════════════════════════════════════════════");
        System.out.println("    " + title);
        System.out.println("════════════════════════════════════════════════════════════");
    }
    
    public static void printSubHeader(String title) {
        System.out.println("\n" + title);
        System.out.println("────────────────────────────────────────────────────────────");
    }
    
    public static void printSeparator() {
        System.out.println("────────────────────────────────────────────────────────────");
    }
    
    public static void printSuccess(String message) {
        System.out.println("\n✓ " + message);
    }
    
    public static void printError(String message) {
        System.out.println("\n✗ " + message);
    }
    
    public static void printWarning(String message) {
        System.out.println("\n⚠ " + message);
    }
    
    public static void printInfo(String message) {
        System.out.println("\nℹ " + message);
    }
    
    // Display ALL BOOKS - Simple summary (NO HISTORY)
    public static void displayBookList(List<Book> books, List<Transaction> allTransactions, UserManager userManager) {
        if (books == null || books.isEmpty()) {
            printInfo("No books found.");
            return;
        }
        
        System.out.println("\nTotal Books: " + books.size());
        printSeparator();
        
        int count = 1;
        for (Book book : books) {
            System.out.println(count + ". " + book.getTitle() + " by " + book.getAuthor());
            System.out.println("   ID: " + book.getBookId() + " | Category: " + book.getCategory() + " | Status: " + book.getState());
            
            if (book.getCurrentBorrowerId() != null && userManager != null) {
                User borrower = userManager.getUser(book.getCurrentBorrowerId());
                if (borrower != null) {
                    System.out.println("   Currently borrowed by: " + borrower.getName() + " (Due: " + book.getDueDate() + ")");
                }
            }
            
            if (book.getReservedByUserId() != null && userManager != null) {
                User reserver = userManager.getUser(book.getReservedByUserId());
                if (reserver != null) {
                    System.out.println("   Reserved by: " + reserver.getName());
                }
            }
            
            System.out.println();
            count++;
        }
        
        printSeparator();
    }
    
    public static void displayBookList(List<Book> books) {
        displayBookList(books, null, null);
    }
    
    // Display book details with FULL HISTORY
    public static void displayBookDetails(Book book, List<Transaction> allTransactions, UserManager userManager) {
        if (book == null) {
            printError("Book not found.");
            return;
        }
        
        printSeparator();
        System.out.println(book.toString());
        System.out.println("\nStatus: " + book.getState());
        
        if (book.getCurrentBorrowerId() != null && userManager != null) {
            User borrower = userManager.getUser(book.getCurrentBorrowerId());
            if (borrower != null) {
                System.out.println("Borrower: " + borrower.getName() + " (Due: " + book.getDueDate() + ")");
            }
        }
        
        if (book.getReservedByUserId() != null && userManager != null) {
            User reserver = userManager.getUser(book.getReservedByUserId());
            if (reserver != null) {
                System.out.println("Reserved by: " + reserver.getName());
            }
        }
        
        if (allTransactions != null) {
            List<Transaction> bookTrans = allTransactions.stream()
                .filter(t -> t.getBookId().equals(book.getBookId()) && t.getTransactionType().equals("BORROW"))
                .collect(java.util.stream.Collectors.toList());
            
            if (!bookTrans.isEmpty()) {
                System.out.println("\nBorrowing History (" + bookTrans.size() + " times):");
                for (int i = 0; i < bookTrans.size(); i++) {
                    Transaction trans = bookTrans.get(i);
                    User borrower = userManager != null ? userManager.getUser(trans.getUserId()) : null;
                    String name = borrower != null ? borrower.getName() : trans.getUserId();
                    String status = trans.getReturnDate() != null ? "Returned " + trans.getReturnDate() : "Current";
                    System.out.println("  " + (i + 1) + ". " + name + " - " + trans.getBorrowDate() + " (" + status + ")");
                }
            }
        }
        
        printSeparator();
    }
    
    public static void displayBookDetails(Book book) {
        displayBookDetails(book, null, null);
    }
    
    // Display MINIMAL book info for borrow screen
    public static void displayBookMinimal(Book book) {
        if (book == null) {
            printError("Book not found.");
            return;
        }
        
        System.out.println("\nBook: " + book.getTitle() + " by " + book.getAuthor());
        System.out.println("Category: " + book.getCategory());
    }
    
    // Display ALL USERS - Simple summary (NO HISTORY)
    public static void displayUserList(List<User> users, List<Transaction> allTransactions, LibraryManager libraryManager) {
        if (users == null || users.isEmpty()) {
            printInfo("No users found.");
            return;
        }
        
        System.out.println("\nTotal Users: " + users.size());
        printSeparator();
        
        int count = 1;
        for (User user : users) {
            System.out.println(count + ". " + user.getName() + " (" + user.getMembershipType() + ")");
            System.out.println("   ID: " + user.getUserId() + " | Email: " + user.getEmail() + " | Contact: " + user.getContactNumber());
            System.out.println("   Currently Borrowed: " + user.getCurrentBorrowedBooks().size() + " | Total Fines: LKR " + user.getTotalFines());
            
            if (!user.getCurrentBorrowedBooks().isEmpty() && libraryManager != null) {
                System.out.println("   Current Books:");
                for (String bookId : user.getCurrentBorrowedBooks()) {
                    Book book = libraryManager.getBook(bookId);
                    if (book != null) {
                        System.out.println("     - " + book.getTitle() + " (" + book.getCategory() + ") - Due: " + book.getDueDate());
                    }
                }
            }
            
            if (libraryManager != null) {
                List<Book> reservedBooks = new java.util.ArrayList<>();
                for (Book book : libraryManager.getAllBooks()) {
                    if (book.getReservedByUserId() != null && book.getReservedByUserId().equals(user.getUserId())) {
                        reservedBooks.add(book);
                    }
                }
                
                if (!reservedBooks.isEmpty()) {
                    System.out.println("   Reserved Books:");
                    for (Book book : reservedBooks) {
                        System.out.println("     - " + book.getTitle() + " (" + book.getCategory() + ")");
                    }
                }
            }
            
            System.out.println();
            count++;
        }
        
        printSeparator();
    }
    
    public static void displayUserList(List<User> users) {
        displayUserList(users, null, null);
    }
    
    // Display user details with FULL HISTORY
    public static void displayUserDetails(User user, List<Transaction> allTransactions, LibraryManager libraryManager) {
        if (user == null) {
            printError("User not found.");
            return;
        }
        
        printSeparator();
        System.out.println(user.toString());
        
        if (!user.getCurrentBorrowedBooks().isEmpty() && libraryManager != null) {
            System.out.println("\nCurrently Borrowed:");
            for (int i = 0; i < user.getCurrentBorrowedBooks().size(); i++) {
                Book book = libraryManager.getBook(user.getCurrentBorrowedBooks().get(i));
                if (book != null) {
                    System.out.println("  " + (i + 1) + ". " + book.getTitle() + " (" + book.getCategory() + ") - Due: " + book.getDueDate());
                    
                    if (allTransactions != null) {
                        Transaction active = allTransactions.stream()
                            .filter(t -> t.getUserId().equals(user.getUserId()) && t.getBookId().equals(book.getBookId()) && t.getReturnDate() == null)
                            .findFirst().orElse(null);
                        
                        if (active != null && active.isOverdue()) {
                            System.out.println("     ⚠ OVERDUE by " + active.getDaysOverdue() + " days");
                        }
                    }
                }
            }
        }
        
        if (libraryManager != null) {
            List<Book> reserved = new java.util.ArrayList<>();
            for (Book book : libraryManager.getAllBooks()) {
                if (book.getReservedByUserId() != null && book.getReservedByUserId().equals(user.getUserId())) {
                    reserved.add(book);
                }
            }
            
            if (!reserved.isEmpty()) {
                System.out.println("\nReserved:");
                for (int i = 0; i < reserved.size(); i++) {
                    System.out.println("  " + (i + 1) + ". " + reserved.get(i).getTitle() + " (" + reserved.get(i).getCategory() + ")");
                }
            }
        }
        
        if (allTransactions != null) {
            List<Transaction> history = allTransactions.stream()
                .filter(t -> t.getUserId().equals(user.getUserId()) && t.getTransactionType().equals("BORROW"))
                .collect(java.util.stream.Collectors.toList());
            
            if (!history.isEmpty()) {
                System.out.println("\nBorrowing History (" + history.size() + " books):");
                for (int i = 0; i < history.size(); i++) {
                    Transaction trans = history.get(i);
                    Book book = libraryManager != null ? libraryManager.getBook(trans.getBookId()) : null;
                    String title = book != null ? book.getTitle() : trans.getBookId();
                    String status = trans.getReturnDate() != null ? "Returned " + trans.getReturnDate() : "Current";
                    System.out.println("  " + (i + 1) + ". " + title + " - " + trans.getBorrowDate() + " (" + status + ")");
                }
            }
        }
        
        printSeparator();
    }
    
    public static void displayUserDetails(User user) {
        displayUserDetails(user, null, null);
    }
    
    // Display MINIMAL user info for borrow screen
    public static void displayUserMinimal(User user) {
        if (user == null) {
            printError("User not found.");
            return;
        }
        
        System.out.println("\nUser: " + user.getName() + " (" + user.getMembershipType() + ")");
    }
    
    // Display all currently BORROWED books
    public static void displayBorrowedBooks(List<Book> allBooks, List<Transaction> allTransactions, UserManager userManager) {
        if (allBooks == null || allBooks.isEmpty()) {
            printInfo("No books in library.");
            return;
        }
        
        List<Book> borrowedBooks = allBooks.stream()
            .filter(book -> book.getState() == enums.BookState.BORROWED)
            .collect(java.util.stream.Collectors.toList());
        
        if (borrowedBooks.isEmpty()) {
            printInfo("No books are currently borrowed.");
            return;
        }
        
        System.out.println("\nTotal Borrowed Books: " + borrowedBooks.size());
        printSeparator();
        
        int count = 1;
        for (Book book : borrowedBooks) {
            System.out.println(count + ". " + book.getTitle() + " by " + book.getAuthor());
            System.out.println("   ID: " + book.getBookId() + " | Category: " + book.getCategory());
            
            if (book.getCurrentBorrowerId() != null && userManager != null) {
                User borrower = userManager.getUser(book.getCurrentBorrowerId());
                if (borrower != null) {
                    System.out.println("   Borrowed by: " + borrower.getName() + " (" + borrower.getMembershipType() + ")");
                    System.out.println("   Due Date: " + book.getDueDate());
                    
                    if (allTransactions != null) {
                        Transaction activeTrans = allTransactions.stream()
                            .filter(t -> t.getBookId().equals(book.getBookId()) && 
                                       t.getUserId().equals(borrower.getUserId()) && 
                                       t.getReturnDate() == null)
                            .findFirst()
                            .orElse(null);
                        
                        if (activeTrans != null && activeTrans.isOverdue()) {
                            System.out.println("   ⚠ OVERDUE by " + activeTrans.getDaysOverdue() + " days");
                        }
                    }
                }
            }
            
            System.out.println();
            count++;
        }
        
        printSeparator();
    }
    
    // Display all currently RESERVED books
    public static void displayReservedBooks(List<Book> allBooks, UserManager userManager) {
        if (allBooks == null || allBooks.isEmpty()) {
            printInfo("No books in library.");
            return;
        }
        
        List<Book> reservedBooks = allBooks.stream()
            .filter(book -> book.getReservedByUserId() != null)
            .collect(java.util.stream.Collectors.toList());
        
        if (reservedBooks.isEmpty()) {
            printInfo("No books are currently reserved.");
            return;
        }
        
        System.out.println("\nTotal Reserved Books: " + reservedBooks.size());
        printSeparator();
        
        int count = 1;
        for (Book book : reservedBooks) {
            System.out.println(count + ". " + book.getTitle() + " by " + book.getAuthor());
            System.out.println("   ID: " + book.getBookId() + " | Category: " + book.getCategory());
            System.out.println("   Current Status: " + book.getState());
            
            if (book.getReservedByUserId() != null && userManager != null) {
                User reserver = userManager.getUser(book.getReservedByUserId());
                if (reserver != null) {
                    System.out.println("   Reserved by: " + reserver.getName() + " (" + reserver.getMembershipType() + ")");
                }
            }
            
            if (book.getCurrentBorrowerId() != null && userManager != null) {
                User borrower = userManager.getUser(book.getCurrentBorrowerId());
                if (borrower != null) {
                    System.out.println("   Currently borrowed by: " + borrower.getName() + " (Due: " + book.getDueDate() + ")");
                }
            }
            
            System.out.println();
            count++;
        }
        
        printSeparator();
    }
    
    public static void displayTransactionList(List<Transaction> transactions) {
        if (transactions == null || transactions.isEmpty()) {
            printInfo("No transactions found.");
            return;
        }
        
        System.out.println("\nTotal: " + transactions.size());
        printSeparator();
        
        for (int i = 0; i < transactions.size(); i++) {
            Transaction trans = transactions.get(i);
            System.out.println((i + 1) + ". " + trans.getTransactionType() + " | Book: " + trans.getBookId() + 
                             " | User: " + trans.getUserId() + " | " + trans.getBorrowDate() +
                             (trans.isOverdue() ? " [OVERDUE]" : ""));
        }
        
        printSeparator();
    }
    
    public static void pressEnterToContinue(java.util.Scanner scanner) {
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }
    
    public static void clearScreen() {
        for (int i = 0; i < 50; i++) System.out.println();
    }
}