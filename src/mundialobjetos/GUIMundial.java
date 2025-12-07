/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package mundialobjetos;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.Action;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

/**
 *
 * @author dam1
 */
public class GUIMundial extends javax.swing.JFrame {

    /**
     * Creates new form GUIMundial
     */
    public GUIMundial(ArrayList<Seleccion> seleccion, ArrayList<Jugadores> jugadores) {
        GridLayout gl = new GridLayout(2, 2);
        setLayout(gl);

        JPanel panel_arribaizq = new JPanel();
        JPanel panel_arribader = new JPanel();
        JPanel panel_abajoizq = new JPanel();
        JPanel panel_abajoder = new JPanel();

//            ImageIcon icon1 = new ImageIcon("Imagenes/ESPIMAGEN.png");
//            ImageIcon icon2 = new ImageIcon("ruta/a/tu/imagen.png");
//            ImageIcon icon3 = new ImageIcon("ruta/a/tu/imagen.png");
//            ImageIcon icon4 = new ImageIcon("ruta/a/tu/imagen.png");
        JLabel aizq = new JLabel("ESP");
        JButton BottonArribaIzq = new JButton("Mostrar Seleccion Española");

        JLabel ader = new JLabel("FRA");
        JButton BottonArribaDer = new JButton("Mostrar Seleccion Francesa");

        JLabel bizq = new JLabel("POL");
        JButton BottonAbajoIzq = new JButton("Mostrar Seleccion Polonesa");

        JLabel bder = new JLabel("RUS");
        JButton BottonAbajoDer = new JButton("Mostrar Seleccion Rusa");

        panel_arribaizq.add(aizq);
        panel_arribaizq.add(BottonArribaIzq);

        panel_arribader.add(ader);
        panel_arribader.add(BottonArribaDer);

        panel_abajoizq.add(bizq);
        panel_abajoizq.add(BottonAbajoIzq);

        panel_abajoder.add(bder);
        panel_abajoder.add(BottonAbajoDer);

        add(panel_arribaizq);
        add(panel_arribader);
        add(panel_abajoizq);
        add(panel_abajoder);

        BottonArribaIzq.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFrame frameESP = new JFrame();
                frameESP.setVisible(true);
                frameESP.setBounds(300, 300, 500, 500);
                frameESP.setDefaultCloseOperation(EXIT_ON_CLOSE);

                JPanel panelEsp = new JPanel();
                int jugadoresEspanoles = 0;
                for (Jugadores jugador : jugadores) {
                    if (jugador.getSeleccion().equals("España")) {
                        jugadoresEspanoles++;
                    }
                }
                GridLayout glesp = new GridLayout(jugadoresEspanoles + 1, 2);
                panelEsp.setLayout(glesp);

                JLabel labelNombre = new JLabel("Nombre");
                JLabel labelSeleccion = new JLabel("Selección");

                panelEsp.add(labelNombre);
                panelEsp.add(labelSeleccion);

                for (Jugadores jugador : jugadores) {
                    if (jugador.getSeleccion().equals("España")) {
                        JLabel panelJugadores = new JLabel(jugador.getNombre());
                        JLabel panelSelecciones = new JLabel(jugador.getSeleccion());
                        panelEsp.add(panelJugadores);
                        panelEsp.add(panelSelecciones);
                    }
                }

                frameESP.add(panelEsp);

            }

        });

        BottonArribaDer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFrame frameFRA = new JFrame();
                frameFRA.setVisible(true);
                frameFRA.setBounds(300, 300, 500, 500);
                frameFRA.setDefaultCloseOperation(EXIT_ON_CLOSE);

                JPanel panelFra = new JPanel();
                int jugadoresFranceses = 0;
                for (Jugadores j : jugadores) {
                    if (j.getSeleccion().equals("Francia")) {
                        jugadoresFranceses++;
                    }

                }

                GridLayout glfra = new GridLayout(jugadoresFranceses + 1, 2);
                panelFra.setLayout(glfra);

                JLabel franombre = new JLabel("Nombre");
                JLabel fraSeleccion = new JLabel("Seleccion");

                panelFra.add(franombre);
                panelFra.add(fraSeleccion);

                for (Jugadores ju : jugadores) {
                    if (ju.getSeleccion().equals("Francia")) {   
                            JLabel jugadoresfranceses = new JLabel(ju.getNombre());
                            JLabel selecfrancesa = new JLabel(ju.getSeleccion());

                            panelFra.add(jugadoresfranceses);
                            panelFra.add(selecfrancesa);

                        
                    }
                }

                frameFRA.add(panelFra);
            }

        });

    }

    private GUIMundial() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(GUIMundial.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(GUIMundial.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(GUIMundial.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(GUIMundial.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new GUIMundial().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
