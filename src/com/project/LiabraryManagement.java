package com.project;

import java.util.Scanner;

public class LiabraryManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        while (true) {
            System.out.println("\n--- Library Management System ---");
            System.out.println("1. Add Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Search Book by Title");
            System.out.println("4. Borrow Book");
            System.out.println("5. Return Book");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.print("Enter book type (1 for Fiction, 2 for Non-Fiction): ");
                    int type = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter book title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter author: ");
                    String author = sc.nextLine();
                    System.out.print("Enter number of copies: ");
                    int copies = sc.nextInt();
                    sc.nextLine();

                    if (type == 1) {
                        System.out.print("Enter genre: ");
                        String genre = sc.nextLine();
                        library.addBook(new FictionBook(title, author, copies, genre));
                    } else if (type == 2) {
                        System.out.print("Enter subject: ");
                        String subject = sc.nextLine();
                        library.addBook(new NonFictionBook(title, author, copies, subject));
                    } else {
                        System.out.println("Invalid book type!");
                    }
                    break;

                case 2:
                    library.displayAllBooks();
                    break;

                case 3:
                    System.out.print("Enter title to search: ");
                    String searchTitle = sc.nextLine();
                    Book found = library.searchBook(searchTitle);
                    if (found != null)
                        found.displayDetails();
                    else
                        System.out.println("Book not found.");
                    break;

                case 4:
                    System.out.print("Enter title to borrow: ");
                    String borrowTitle = sc.nextLine();
                    Book b1 = library.searchBook(borrowTitle);
                    if (b1 != null)
                        b1.borrowBook();
                    else
                        System.out.println("Book not found.");
                    break;

                case 5:
                    System.out.print("Enter title to return: ");
                    String returnTitle = sc.nextLine();
                    Book b2 = library.searchBook(returnTitle);
                    if (b2 != null)
                        b2.returnBook();
                    else
                        System.out.println("Book not found.");
                    break;

                case 6:
                    System.out.println("Exiting... Goodbye!");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
