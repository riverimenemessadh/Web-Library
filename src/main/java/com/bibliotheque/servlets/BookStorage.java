package com.bibliotheque.servlets;

import java.util.ArrayList;
import java.util.List;


public class BookStorage {
    
    
    private static List<Book> books = new ArrayList<>();
    
    /**
     * @param 
     */
    public static void addBook(Book book) {
        books.add(book);
    }
    
    /**
     * @return 
     */
    public static List<Book> getAllBooks() {
        return new ArrayList<>(books); 
    }
    
    /**
     * @param 
     * @return 
     */
    public static Book searchByTitle(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }
        }
        return null; 
    }
}