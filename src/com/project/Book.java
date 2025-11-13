package com.project;

public class Book {
    private String title;
    private String author;
    private int copies;

    public Book(String title, String author, int copies) {
        this.title = title;
        this.author = author;
        this.copies = copies;
    }

    public void borrowBook() {
        if (copies > 0) {
            copies--;
            System.out.println("Book borrowed successfully!");
        } else {
            System.out.println("No copies available!");
        }
    }

    public void returnBook() {
        copies++;
        System.out.println("Book returned successfully!");
    }

    public void displayDetails() {
        System.out.println("Title: " + title + ", Author: " + author + ", Copies: " + copies);
    }

    public String getTitle() { return title; }
    public int getCopies() { return copies; }
}

