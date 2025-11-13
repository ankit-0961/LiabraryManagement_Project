package com.project;

public class Library {
    private Book[] books = new Book[100];
    private int bookCount = 0;

    
    public void addBook(Book book) {
        books[bookCount++] = book;
        System.out.println(book.getTitle() + " added to the library.");
    }

 
    public void displayAllBooks() {
        if (bookCount == 0) {
            System.out.println("No books in the library.");
            return;
        }
        for (int i = 0; i < bookCount; i++) {
            books[i].displayDetails();
        }
    }

   
    public Book searchBook(String title) {
        for (int i = 0; i < bookCount; i++) {
            if (books[i].getTitle().equalsIgnoreCase(title)) {
                return books[i];
            }
        }
        return null;
    }
}
