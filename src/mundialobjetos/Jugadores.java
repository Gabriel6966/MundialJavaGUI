/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mundialobjetos;

import java.io.Serializable;

/**
 *
 * @author dam1
 */
public class Jugadores implements Serializable{
    public final static long SerialID= 212421342; 
    public String nombre;
    public String seleccion;

    public Jugadores() {
    }

    public Jugadores(String nombre, String seleccion) {
        this.nombre = nombre;
        this.seleccion = seleccion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getSeleccion() {
        return seleccion;
    }

    public void setSeleccion(String seleccion) {
        this.seleccion = seleccion;
    }

    @Override
    public String toString() {
        return "Jugadores{" + "nombre=" + nombre + ", seleccion=" + seleccion + '}';
    }
    
    
    
}
