/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lista_de_amigos;

/**
 *
 * @author nelson
 */
public class Amigos {
 
    private String nombre;
    private String apellido;
    private String apodo;
    private int edad;
    private String estadoSentimental;

    public Amigos(String nombre, String apellido, String apodo, int edad, String estadoSentimental) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.apodo = apodo;
        this.edad = edad;
        this.estadoSentimental = estadoSentimental;
    }

    public String getEstadoSentimental() {
        return estadoSentimental;
    }

    @Override
    public String toString() {
        return nombre + " " + apellido + " (" + apodo + "), Edad: " + edad + ", Estado: " + estadoSentimental;
    }
}