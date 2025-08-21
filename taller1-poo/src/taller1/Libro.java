/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller1;

import java.util.*;

/**
 *
 * @author usuario
 */
public class Libro {
    private String title;
    private int year;
    private String author;
    
    public void MostrarInfo(){
        System.out.println("titulo: " + title);
        System.out.println("author: " + author);
        System.out.println("year: " + year);
        System.out.println("-------------------");
    }
    /**
     * @return the type
     */
    public String getTitle() {
        return title;
    }

    /**
     * @param title the type to set
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * @return the year
     */
    public int getYear() {
        return year;
    }

    /**
     * @param year the year to set
     */
    public void setYear(int year) {
        this.year = year;
    }

    /**
     * @return the author
     */
    public String getAuthor() {
        return author;
    }

    /**
     * @param author the author to set
     */
    public void setAuthor(String author) {
        this.author = author;
    }
    
    
}
