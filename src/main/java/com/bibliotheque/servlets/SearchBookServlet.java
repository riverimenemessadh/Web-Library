package com.bibliotheque.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


public class SearchBookServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        
        String searchQuery = request.getParameter("query");
        
        
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Search Results</title>");
        out.println("<link rel='stylesheet' href='css/style.css'>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='container'>");
        out.println("<h1>🔍 Search Results</h1>");
        
        
        if (searchQuery == null || searchQuery.trim().isEmpty()) {
            out.println("<p class='error'>Please enter a search term.</p>");
            out.println("<a href='searchBook.html' class='btn'>Back to Search</a>");
        } else {
            
            Book foundBook = BookStorage.searchByTitle(searchQuery.trim());
            
            if (foundBook != null) {
                
                out.println("<div class='search-result success'>");
                out.println("<h2> Book Found!</h2>");
                out.println("<div class='book-details'>");
                out.println("<p><strong>Title:</strong> " + foundBook.getTitle() + "</p>");
                out.println("<p><strong>Author:</strong> " + foundBook.getAuthor() + "</p>");
                out.println("<p><strong>Year:</strong> " + foundBook.getYear() + "</p>");
                out.println("</div>");
                out.println("</div>");
            } else {
                
                out.println("<div class='search-result error'>");
                out.println("<h2> Book Not Found</h2>");
                out.println("<p>No book with the title '<em>" + searchQuery + "</em>' was found in the library.</p>");
                out.println("</div>");
            }
            
            out.println("<a href='searchBook.html' class='btn'>Search Again</a> ");
            out.println("<a href='ListBookServlet' class='btn'>View All Books</a>");
        }
        
        out.println("<a href='index.html' class='btn'>Back to Home</a>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }
}