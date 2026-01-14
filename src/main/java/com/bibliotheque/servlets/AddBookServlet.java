package com.bibliotheque.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


public class AddBookServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

       
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");

        
        String title = request.getParameter("title");
        String author = request.getParameter("author");
        String year = request.getParameter("year");

        PrintWriter out = response.getWriter();

        
        if (title == null || title.trim().isEmpty()
                || author == null || author.trim().isEmpty()
                || year == null || year.trim().isEmpty()) {

            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<title>Error</title>");
            out.println("<link rel='stylesheet' href='css/style.css'>");
            out.println("</head>");
            out.println("<body>");
            out.println("<div class='container'>");
            out.println("<h2> Error: All fields are required!</h2>");
            out.println("<a href='addBook.html' class='btn'>Go back to Add Book</a>");
            out.println("<a href='index.html' class='btn'>Back to Home</a>");
            out.println("</div>");
            out.println("</body>");
            out.println("</html>");
            return;
        }

        
        Book newBook = new Book(title.trim(), author.trim(), year.trim());

        
        BookStorage.addBook(newBook);

        
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Success</title>");
        out.println("<link rel='stylesheet' href='css/style.css'>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='container'>");
        out.println("<h2> Book added successfully!</h2>");
        out.println("<div class='book-details'>");
        out.println("<p><strong>Title:</strong> " + title + "</p>");
        out.println("<p><strong>Author:</strong> " + author + "</p>");
        out.println("<p><strong>Year:</strong> " + year + "</p>");
        out.println("</div>");
        out.println("<a href='index.html' class='btn'>Back to Home</a> ");
        out.println("<a href='addBook.html' class='btn'>Add Another Book</a>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }
}
