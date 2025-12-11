package services;

import models.Book;
import models.Transaction;
import enums.Category;
import enums.BookState;
import patterns.builder.BookBuilder;
import patterns.state.BookStateManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class LibraryManager {
    
    private Map<String, Book> books;  // bookId -> Book
    private List<Transaction> transactions;
    private int bookCounter;
    
    public LibraryManager() {
        this.books = new HashMap<>();
        this.transactions = new ArrayList<>();
        this.bookCounter = 1000;
    }
    
    // Add a new book (simple)
    public boolean addBook(String title, String author, Category category, String isbn) {
        String bookId = "B" + (++bookCounter);
        Book book = new Book(bookId, title, author, category, isbn);
        books.put(bookId, book);
        System.out.println("✓ Book added successfully! Book ID: " + bookId);
        return true;
    }
    
    // Add a book using Builder pattern
    public boolean addBookWithBuilder(BookBuilder builder) {
        Book book = builder.build();
        if (books.containsKey(book.getBookId())) {
            System.out.println("✗ Book with ID " + book.getBookId() + " already exists!");
            return false;
        }
        books.put(book.getBookId(), book);
        System.out.println("✓ Book added successfully with metadata! Book ID: " + book.getBookId());
        return true;
    }
    
    // Update book details
    public boolean updateBook(String bookId, String title, String author, Category category, String isbn) {
        Book book = books.get(bookId);
        if (book == null) {
            System.out.println("✗ Book not found with ID: " + bookId);
            return false;
        }
        
        if (title != null && !title.isEmpty()) book.setTitle(title);
        if (author != null && !author.isEmpty()) book.setAuthor(author);
        if (category != null) book.setCategory(category);
        if (isbn != null && !isbn.isEmpty()) book.setIsbn(isbn);
        
        System.out.println("✓ Book updated successfully!");
        return true;
    }
    
    // Remove a book
    public boolean removeBook(String bookId) {
        Book book = books.get(bookId);
        if (book == null) {
            System.out.println("✗ Book not found with ID: " + bookId);
            return false;
        }
        
        // Check if book is currently borrowed
        if (book.getState() == BookState.BORROWED) {
            System.out.println("✗ Cannot remove: Book is currently borrowed!");
            return false;
        }
        
        books.remove(bookId);
        System.out.println("✓ Book removed successfully!");
        return true;
    }
    
    // Search books by title
    public List<Book> searchBooksByTitle(String title) {
        return books.values().stream()
                .filter(book -> book.getTitle().toLowerCase().contains(title.toLowerCase()))
                .collect(Collectors.toList());
    }
    
    // Search books by author
    public List<Book> searchBooksByAuthor(String author) {
        return books.values().stream()
                .filter(book -> book.getAuthor().toLowerCase().contains(author.toLowerCase()))
                .collect(Collectors.toList());
    }
    
    // Search books by category
    public List<Book> searchBooksByCategory(Category category) {
        return books.values().stream()
                .filter(book -> book.getCategory() == category)
                .collect(Collectors.toList());
    }
    
    // Get all available books
    public List<Book> getAvailableBooks() {
        return books.values().stream()
                .filter(book -> book.getState() == BookState.AVAILABLE)
                .collect(Collectors.toList());
    }
    
    // Get all borrowed books
    public List<Book> getBorrowedBooks() {
        return books.values().stream()
                .filter(book -> book.getState() == BookState.BORROWED)
                .collect(Collectors.toList());
    }
    
    // Get all reserved books
    public List<Book> getReservedBooks() {
        return books.values().stream()
                .filter(book -> book.getState() == BookState.RESERVED)
                .collect(Collectors.toList());
    }
    
    // Get book by ID
    public Book getBook(String bookId) {
        return books.get(bookId);
    }
    
    // Get all books
    public List<Book> getAllBooks() {
        return new ArrayList<>(books.values());
    }
    
    // Add transaction
    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }
    
    // Get all transactions
    public List<Transaction> getAllTransactions() {
        return new ArrayList<>(transactions);
    }
    
    // Get transactions by user
    public List<Transaction> getTransactionsByUser(String userId) {
        return transactions.stream()
                .filter(t -> t.getUserId().equals(userId))
                .collect(Collectors.toList());
    }
    
    // Get transactions by book
    public List<Transaction> getTransactionsByBook(String bookId) {
        return transactions.stream()
                .filter(t -> t.getBookId().equals(bookId))
                .collect(Collectors.toList());
    }
    
    // Get overdue transactions
    public List<Transaction> getOverdueTransactions() {
        return transactions.stream()
                .filter(Transaction::isOverdue)
                .collect(Collectors.toList());
    }
    
    // Get most borrowed books
    public List<Map.Entry<String, Long>> getMostBorrowedBooks(int limit) {
        Map<String, Long> borrowCount = new HashMap<>();
        
        for (Transaction transaction : transactions) {
            if (transaction.getTransactionType().equals("BORROW")) {
                String bookId = transaction.getBookId();
                borrowCount.put(bookId, borrowCount.getOrDefault(bookId, 0L) + 1);
            }
        }
        
        return borrowCount.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(limit)
                .collect(Collectors.toList());
    }
    
    // Display all books
    public void displayAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
            return;
        }
        
        System.out.println("\n========== ALL BOOKS ==========");
        for (Book book : books.values()) {
            System.out.println("\n" + book.toString());
            System.out.println("-----------------------------------");
        }
        System.out.println("Total Books: " + books.size());
    }
    
    // Get total book count
    public int getTotalBookCount() {
        return books.size();
    }
}
