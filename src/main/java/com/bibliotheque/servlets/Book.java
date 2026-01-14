package com.bibliotheque.servlets;


public class Book {
   
    private String title;
    private String author;
    private String year;
    
    /**
     * @param 
     * @param
     * @param 
     */

    public Book(String title, String author, String year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }
    
    /**
     * @return 
     */
    public String getTitle() {
        return title;
    }
    
    /**
     * @param 
     */
    public void setTitle(String title) {
        this.title = title;
    }
    
    /**
     * @return 
     */
    public String getAuthor() {
        return author;
    }
    
    /**
     * @param 
     */
    public void setAuthor(String author) {
        this.author = author;
    }
    
    /**
     * @return 
     */
    public String getYear() {
        return year;
    }
    
    /**
     * @param 
     */
    public void setYear(String year) {
        this.year = year;
    }
    
    
    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", year='" + year + '\'' +
                '}';
    }
}