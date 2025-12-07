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
public class Seleccion implements Serializable{
    public final static long SerialID= 324234234;
    public String Pais;

    public Seleccion() {
    }

    public Seleccion(String Pais) {
        this.Pais = Pais;
    }
    

    public String getPais() {
        return Pais;
    }

    public void setPais(String Pais) {
        this.Pais = Pais;
    }

    @Override
    public String toString() {
        return "Seleccion{" + "Pais=" + Pais + '}';
    }
    
    
    
}

