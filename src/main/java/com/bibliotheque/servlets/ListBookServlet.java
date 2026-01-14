package com.bibliotheque.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


public class ListBookServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        
        response.setContentType("text/html; charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        
        List<Book> books = BookStorage.getAllBooks();
        
    
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>All Books</title>");
        out.println("<link rel='stylesheet' href='css/style.css'>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='container'>");
        out.println("<h1> All Books in Library</h1>");
        
        
        if (books.isEmpty()) {
            out.println("<p class='no-books'>No books in the library yet.</p>");
            out.println("<a href='addBook.html' class='btn'>Add Your First Book</a>");
        } else {
            
            out.println("<table>");
            out.println("<thead>");
            out.println("<tr>");
            out.println("<th>Title</th>");
            out.println("<th>Author</th>");
            out.println("<th>Year</th>");
            out.println("</tr>");
            out.println("</thead>");
            out.println("<tbody>");
            
            
            for (Book book : books) {
                out.println("<tr>");
                out.println("<td>" + book.getTitle() + "</td>");
                out.println("<td>" + book.getAuthor() + "</td>");
                out.println("<td>" + book.getYear() + "</td>");
                out.println("</tr>");
            }
            
            out.println("</tbody>");
            out.println("</table>");
            out.println("<p class='book-count'>Total books: " + books.size() + "</p>");
        }
        
        out.println("<a href='index.html' class='btn'>Back to Home</a>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }
}