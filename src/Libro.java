/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Student
 */
public class Libro {
    
   private  String titulo;
    private String autor;
    private int  id;
    private double precio;

    public Libro(String titulo, String autor, int id, double precio) {
        this.titulo = titulo;
        this.autor = autor;
        this.id = id;
        this.precio = precio;
    }
    
    public Libro() {
        this.titulo = "";
        this.autor = "";
        this.id = 0;
        this.precio = 0;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
    
}
