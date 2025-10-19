package model;

public class Book {
   private int id;
   private String title;
   private String author;
    private boolean isAvailable = true;

    public Book(int id, String title, String author){
        this.id = id;
        this.title = title;
        this.author = author;



    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }


    public void displayInfo(){
        System.out.println("model.Book ID: " + id +
                " | Title: " + title +
                " | Author: " + author +
                " | Available: " + (isAvailable ? "Yes" : "No"));
    }
}
