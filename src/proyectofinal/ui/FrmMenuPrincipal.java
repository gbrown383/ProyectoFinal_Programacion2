package proyectofinal.ui;

import javax.swing.*;

/**
 * FrmMenuPrincipal.java
 * Form generado estilo NetBeans (initComponents) con actionPerformed listo.
 */
public class FrmMenuPrincipal extends javax.swing.JFrame {

    // Variables declaration - do not modify
    private javax.swing.JMenuItem miAcerca;
    private javax.swing.JMenuItem miAutores;
    private javax.swing.JMenuItem miCategorias;
    private javax.swing.JMenuItem miCerrarSesion;
    private javax.swing.JMenuItem miLibros;
    private javax.swing.JMenu menuArchivo;
    private javax.swing.JMenu menuAyuda;
    private javax.swing.JMenuBar menuBar;
    // End of variables declaration

    /**
     * Creates new form FrmMenuPrincipal
     */
    public FrmMenuPrincipal() {
        initComponents();
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        menuBar = new javax.swing.JMenuBar();
        menuArchivo = new javax.swing.JMenu();
        miAutores = new javax.swing.JMenuItem();
        miCategorias = new javax.swing.JMenuItem();
        miLibros = new javax.swing.JMenuItem();
        miCerrarSesion = new javax.swing.JMenuItem();
        menuAyuda = new javax.swing.JMenu();
        miAcerca = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Menú Principal");

        menuArchivo.setText("Archivo");

        miAutores.setText("Autores");
        miAutores.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                miAutoresActionPerformed(evt);
            }
        });
        menuArchivo.add(miAutores);

        miCategorias.setText("Categorías");
        miCategorias.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                miCategoriasActionPerformed(evt);
            }
        });
        menuArchivo.add(miCategorias);

        miLibros.setText("Libros");
        miLibros.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                miLibrosActionPerformed(evt);
            }
        });
        menuArchivo.add(miLibros);

        menuArchivo.addSeparator();

        miCerrarSesion.setText("Cerrar sesión");
        miCerrarSesion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                miCerrarSesionActionPerformed(evt);
            }
        });
        menuArchivo.add(miCerrarSesion);

        menuBar.add(menuArchivo);

        menuAyuda.setText("Ayuda");

        miAcerca.setText("Acerca de");
        miAcerca.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                miAcercaActionPerformed(evt);
            }
        });
        menuAyuda.add(miAcerca);

        menuBar.add(menuAyuda);

        setJMenuBar(menuBar);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        // Simple central area, GUI Builder style
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 600, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 380, Short.MAX_VALUE)
        );

        pack();
    }

    // Action: abrir FrmAutores
    private void miAutoresActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            FrmAutores frm = new FrmAutores();
            frm.setVisible(true);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al abrir Autores: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    // Action: abrir FrmCategorias
    private void miCategoriasActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            FrmCategorias frm = new FrmCategorias();
            frm.setVisible(true);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al abrir Categorías: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    // Action: abrir FrmLibros
    private void miLibrosActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            FrmLibros frm = new FrmLibros();
            frm.setVisible(true);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al abrir Libros: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    // Action: abrir FrmAcercaDe
    private void miAcercaActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            FrmAcercaDe frm = new FrmAcercaDe();
            frm.setVisible(true);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al abrir Acerca de: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    // Action: Cerrar sesión -> volver al login
    private void miCerrarSesionActionPerformed(java.awt.event.ActionEvent evt) {
        int r = JOptionPane.showConfirmDialog(this, "¿Cerrar sesión?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (r == JOptionPane.YES_OPTION) {
            new FrmLogin().setVisible(true);
            this.dispose();
        }
    }

    /**
     * Main para probar este formulario.
     */
    public static void main(String args[]) {
        /* Try to set Nimbus look and feel */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            // ignore
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmMenuPrincipal().setVisible(true);
            }
        });
    }
}




















