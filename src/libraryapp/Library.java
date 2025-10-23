/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package libraryapp;

/**
 *
 * @author shaun
 */
public class Library {
    private String title;
    private String author;
    private String isbn;
    private String publisher;

    
    public Library(){
        title = " ";
        author = " ";
        isbn = " ";
        publisher = " ";
    }

    public Library(String title, String author, String isbn, String publisher) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publisher = publisher;
    }
    
    public String getTitle(){
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }
    
    public String getDetails(){
        return "Book Details: "+title+", "+author+", "+isbn+","+publisher;
    }
        
    
}
