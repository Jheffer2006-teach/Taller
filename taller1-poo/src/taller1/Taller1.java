/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package taller1;

import java.util.ArrayList;
import javax.swing.*;

/**
 *
 * @author usuario
 */
public class Taller1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        JTextField BookTitle = new JTextField();
        JTextField BookYear = new JTextField();
        JTextField BookAuthor = new JTextField();
        
        Object[] message = {
            "Book Title:", BookTitle,
            "Book Year:", BookYear,
            "Book Author:", BookAuthor,};
        
        boolean stillActive = true;
        Object[] Options = {"Yes", "Change information", "Show Information"};
        ArrayList<Libro> BookInformation = new ArrayList<>();
    
    do {

            JOptionPane.showMessageDialog(null, "Welcome to our new library!");
            int confirmation = JOptionPane.showOptionDialog(null, "Want to continue?", "Confirmation", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null, Options, Options[0]);
            
        switch (confirmation){
            case 0 -> {
                Libro BookInfo = new Libro();
                JOptionPane.showConfirmDialog(null, message, "Introduce book info", JOptionPane.OK_CANCEL_OPTION);
                BookInfo.setTitle(BookTitle.getText());
                BookInfo.setAuthor(BookAuthor.getText());
                BookInfo.setYear(Integer.valueOf(BookYear.getText()));  

                BookInformation.add(BookInfo);
                JOptionPane.showMessageDialog(null, "Book sarved");
            }
            case 1 -> {
                
                if (BookInformation.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No books available to modify.");
                    } else {       
                    String[] bookTitles = new String[BookInformation.size()];
                        for (int i = 0; i < BookInformation.size(); i++) {
                            bookTitles[i] = BookInformation.get(i).getTitle();
                        }

                    String selectedBook = (String) JOptionPane.showInputDialog(null, "Select a book to modify:", "Change Information", JOptionPane.QUESTION_MESSAGE, null, bookTitles, bookTitles[0]);

                if (selectedBook != null) {
                    for (Libro book : BookInformation) {
                        if (book.getTitle().equals(selectedBook)) {
                        BookTitle.setText(book.getTitle());
                        BookAuthor.setText(book.getAuthor());
                        BookYear.setText(String.valueOf(book.getYear()));

                        int option = JOptionPane.showConfirmDialog(null, message, "Edit book information", JOptionPane.OK_CANCEL_OPTION);

                            if (option == JOptionPane.OK_OPTION) {
                            book.setTitle(BookTitle.getText());
                            book.setAuthor(BookAuthor.getText());
                            book.setYear(Integer.parseInt(BookYear.getText()));

                            JOptionPane.showMessageDialog(null, "Book updated successfully!");
                    }break;
                }
            }
        }
    }
}
                case 2 -> {
                    for(Libro book : BookInformation){
                        book.MostrarInfo();
                    }
                }
                default ->
                    stillActive = false;
            }
        
            }while (stillActive);
            
        }
            
    }  


