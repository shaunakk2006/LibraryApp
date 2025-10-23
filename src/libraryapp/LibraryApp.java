/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package libraryapp;

import javax.swing.JOptionPane;

/**
 *
 * @author shaun
 */
public class LibraryApp {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        LibraryUI myUI = new LibraryUI(); //make an instance of UI class
        String ans;
        do {
            myUI.menu();
            ans = JOptionPane.showInputDialog(null, "Would you like to return to the menu? Yes or No");
        } while (ans.equalsIgnoreCase("yes"));
        
        
    }
}
    
    

