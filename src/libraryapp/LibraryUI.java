/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package libraryapp;

import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author shaun
 */
public class LibraryUI {
    private ArrayList<Library> library;
    public LibraryUI(){
        library = new ArrayList<>();
    }
    public void menu(){
        int ans = Integer.parseInt(JOptionPane.showInputDialog(null, "1. Add \n 2. Print \n 3. Search \n 4. Delete"));
        switch(ans){
            case 1:
                add();
                break;
            case 2:
                print();
                break;
            case 3:
                search();
                break;
            case 4:
                delete();
                break; 
            default:
                break;
        }
    }
        public void add() {
        int type = Integer.parseInt(JOptionPane.showInputDialog(null, "Would to like to add 1. A Book "
                + "or 2. Quit Application"));
        if (type == 1) {
            //declare and createa a new manager object m
            Library l = new Library();
            //get necessary details from user and store in m
            l.setTitle(JOptionPane.showInputDialog(null, "Enter Book title:"));
            l.setAuthor(JOptionPane.showInputDialog(null, "Enter Author:"));
            l.setIsbn(JOptionPane.showInputDialog(null, "Enter Isbn:"));
            l.setPublisher(JOptionPane.showInputDialog(null, "Enter Publisher:"));
        }   
        else if(type==2){
            JOptionPane.showMessageDialog(null, "You have chosen to not enter any books");
        }
    }
    private void print(){
        if (library.isEmpty()){
            JOptionPane.showMessageDialog(null, "Sorry there are no books in the system");
        }else{
        for(int i = 0;i<library.size();i++){
            JOptionPane.showMessageDialog(null, library.get(i).getDetails());

 
            }
 
        }
    }
    private void search(){
        if (library.isEmpty()){
            JOptionPane.showMessageDialog(null, "Sorry there are no books in the system");
        }else{
             String searchTerm = JOptionPane.showInputDialog(null, "Please enter an author to serch for");
           //transvere a ArrayList
           for(Library l:library){
               if(l.getAuthor().equalsIgnoreCase(searchTerm)){
                    JOptionPane.showMessageDialog(null, l.getDetails());
                }
 
            }
 
        }
    }
    private void delete(){
        if (library.isEmpty()){
            JOptionPane.showMessageDialog(null, "Sorry there are no books in the system"); 
       }
       else{
           String searchTerm = JOptionPane.showInputDialog(null, "Please enter an author to delete for");
            for(Library l:library){
               if(l.getAuthor().equalsIgnoreCase(searchTerm)){
                   library.remove(l);
                }
            }
        }
 
    }    
}     
    /*
    private Library library[];
    private int count;
    
    public LibraryUI(){
        count = 0;
        library = new Library [5];
    }
    
    public void menu() {
        int ans = Integer.parseInt(JOptionPane.showInputDialog(null, "1. Add \n 2. Print \n 3. Search \n 4. Delete"));

        switch (ans) {
            case 1:
                add();
                break;
            case 2:
                print();
                break;
            case 3:
                //search();
                break;
            case 4:
                // delete();
                break;
            default:
                break;
        }
    }
        
    public void add() {
        int type = Integer.parseInt(JOptionPane.showInputDialog(null, "Would to like to add 1. A Book "
                + "or 2. Quit Application"));
        if (type == 1) {
            //declare and createa a new manager object m
            Library l = new Library();
            //get necessary details from user and store in m
            l.setTitle(JOptionPane.showInputDialog(null, "Enter Book title:"));
            l.setAuthor(JOptionPane.showInputDialog(null, "Enter Author:"));
            l.setIsbn(JOptionPane.showInputDialog(null, "Enter Isbn:"));
            l.setPublisher(JOptionPane.showInputDialog(null, "Enter Publisher:"));

            //store the object in the array
            library[count] = l;
            //count that the employee was added
            count++;
        } else if (type == 2) {
            //declare and create a new object
            JOptionPane.showMessageDialog(null, "You have chosen to not enter any books");
            
        }
    }

    public void print() {
        if (count == 0) {
            JOptionPane.showMessageDialog(null, "Sorry there are no books to print");
        } else {
            for (int i = 0; i < count++; i++) {
                Library l = library[i];
                if (l instanceof Library) {
                    JOptionPane.showMessageDialog(null, "Title: " + l.getTitle() + ", Author: " + l.getAuthor() + ", Isbn: " + l.getIsbn() + ", Publisher: "
                            + l.getPublisher());
                }
            }

        }
    }
    public void search(){
        if(count==0){
            JOptionPane.showMessageDialog(null,"Sorry, there are no books to search");
        }
        else{
            String searchTerm = JOptionPane.showInputDialog(null,"Please enter book to search for");
            
            for(int i =0; i< count; i++){
                if(library[i].getTitle().equalsIgnoreCase(searchTerm)){
                    JOptionPane.showMessageDialog(null, library[i].getDetails());
                }
            }
        }
    }
    public void delete(){
        if(count==0){
            JOptionPane.showMessageDialog(null, "Sorry, there are no books to delete");
        }
        else{
            String searchTerm = JOptionPane.showInputDialog(null, "Please enter an book to delete");
            for(int i = 0; i< count; i++){
                if(library[i].getTitle().equalsIgnoreCase(searchTerm)){
                    library[i]=library[count-1];
                    count--;
                    JOptionPane.showMessageDialog(null,"Book with id " +searchTerm+" has been successfully deleted");
                }
            }
        }
    }
    
}
*/