/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mundialobjetos;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author dam1
 */
public class MundialObjetos {

    public static ArrayList<Seleccion> seleccion = new ArrayList<Seleccion>();
    public static ArrayList<Jugadores> jugadores = new ArrayList<Jugadores>();

    /**
     * @param args the command line arguments
     */
    public static void EscribirSeleccion(Seleccion s1, Seleccion s2, Seleccion s3, Seleccion s4) {
        try {
            FileOutputStream fos = new FileOutputStream("seleccion.dat");
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(s1);
            oos.writeObject(s2);
            oos.writeObject(s3);
            oos.writeObject(s4);
            oos.flush();
        } catch (FileNotFoundException ex) {
            System.out.println("No existe el fichero");
        } catch (IOException ex) {
            System.out.println("Error al leer el fichero ");
        }

    }

    public static void RellenarSeleccion() {
        try {
            FileInputStream fis = new FileInputStream("seleccion.dat");
            ObjectInputStream ois = new ObjectInputStream(fis);

            while (true) {
                Seleccion s = (Seleccion) ois.readObject();
                seleccion.add(s);
            }

        } catch (FileNotFoundException ex) {
            System.out.println("no existe el fichero");
        } catch (IOException ex) {
            System.out.println("No se puede leer el fichero");
        } catch (ClassNotFoundException ex) {
            System.out.println("No se puede leer la clase ");
        }
    }

    public static void main(String[] args) {

        Seleccion s1 = new Seleccion("España");
        Seleccion s2 = new Seleccion("Francia");
        Seleccion s3 = new Seleccion("Polonia");
        Seleccion s4 = new Seleccion("Rusia");

        Seleccion[] selecciones = {s1, s2, s3, s4};
        for (Seleccion s : selecciones) {
            String pais = s.getPais();
            for (int i = 1; i <= 12; i++) {
                Jugadores jugador = new Jugadores("Jugador" + i, pais);
                jugadores.add(jugador);
            }
        }

        EscribirSeleccion(s1, s2, s3, s4);
        RellenarSeleccion();

        System.out.println("\nJugadores creados:");
        for (Jugadores j : jugadores) {
            System.out.println(j.toString());
        }
        for (int i = 0; i < seleccion.size(); i++) {
            System.out.println(seleccion.get(i).toString());
        }

        GUIMundial mundial = new GUIMundial(seleccion, jugadores);
        mundial.setVisible(true);
        mundial.setBounds(50, 50, 300, 300);

    }
}
