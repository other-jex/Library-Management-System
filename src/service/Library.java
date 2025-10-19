package service;

import java.util.ArrayList;
import model.Book;
import model.Member;

public class Library {
    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<Member> members = new ArrayList<>();



    public void addBook(Book book){
        books.add(book);
        System.out.println("Book added Successfully!");
    }

    public void displayAllBook(){
        if(books.isEmpty()){
            System.out.println("No Book in Library!!");
        }else {
            for(Book b : books){
                b.displayInfo();
            }
        }

    }

    public Book searchBookById(int id){
        for(Book b: books){
            if(b.getId() == id){
                return b;
                }
            }
        return null;
    }

    public void registerMember(Member member){
        members.add(member);
        System.out.println("Member registered successfully!");
    }

    public Member searchMemberById(int id){
        for(Member m: members){
            if(m.getMemberId() == id){
                return m;
            }
        }
        return null;
    }

    public void issueBook(int memberId, int bookId){
        Member member = searchMemberById(memberId);
        Book book = searchBookById(bookId);


        if (member == null) {
            System.out.println("❌ Error: Member with ID " + memberId + " not found.");
            return;
        }

        if (book == null) {
            System.out.println("❌ Error: Book with ID " + bookId + " not found.");
            return;
        }

        if (!book.isAvailable()) {
            System.out.println("⚠️ Book is already issued to another member.");
            return;
        }
        member.borrowedBook(book);
        book.setAvailable(false);
        System.out.println("Book issued to " + member.getName());
    }

    public void returnBook(int memberId, int bookId) {
        Member member = searchMemberById(memberId);
        Book book = searchBookById(bookId);

        if (member == null) {
            System.out.println("❌ Error: Member not found.");
            return;
        }

        if (book == null) {
            System.out.println("❌ Error: Book not found.");
            return;
        }


        if (book.isAvailable()) {
            System.out.println("⚠️ Book was not issued. Nothing to return.");
            return;
        }

        book.setAvailable(true);
        member.returnBook(book);
        System.out.println("✅ Book returned successfully!");
    }

    public ArrayList<Book> getAllBooks() {
        return books;
    }

    public ArrayList<Member> getAllMembers() {
        return members;
    }



}
