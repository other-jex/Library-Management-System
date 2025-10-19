package model;

import java.util.ArrayList;

public class Member {
    private int memberId;
    private String name;
    private ArrayList<Book> borrowedBooks = new ArrayList<>();

    public Member(int memberId, String name) {
        this.memberId = memberId;
        this.name = name;

    }

    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ArrayList<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void setBorrowedBooks(ArrayList<Book> borrowedBooks) {
        this.borrowedBooks = borrowedBooks;
    }

    public void borrowedBook(Book book){
        borrowedBooks.add(book);
    }

    public void returnBook(Book book){
        borrowedBooks.remove(book);
    }

    public void displayBorrowedBooks(){
        if(borrowedBooks.isEmpty()){
            System.out.println(name + " has no borrowed books.");
        }else {
            System.out.println("Borrowed books by " + name);
            for(Book b: borrowedBooks){
                b.displayInfo();
            }
        }
    }
}
