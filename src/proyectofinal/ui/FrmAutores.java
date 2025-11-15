package proyectofinal.ui;

import proyectofinal.model.Autor;
import proyectofinal.service.AutorService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class FrmAutores extends javax.swing.JFrame {

    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnListar;
    private javax.swing.JButton btnNuevo;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblNacionalidad;
    private javax.swing.JScrollPane scroll;
    private javax.swing.JTable tblAutores;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtNacionalidad;

    private final AutorService service = new AutorService();
    private DefaultTableModel modelo;

    public FrmAutores() {
        initComponents();
        setLocationRelativeTo(null);
        modelo = new DefaultTableModel(new String[]{"ID","Nombre","Nacionalidad"}, 0);
        tblAutores.setModel(modelo);
        listar();
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {
        lblNombre = new javax.swing.JLabel();
        lblNacionalidad = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        txtNacionalidad = new javax.swing.JTextField();
        btnNuevo = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnListar = new javax.swing.JButton();
        scroll = new javax.swing.JScrollPane();
        tblAutores = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Autores");

        lblNombre.setText("Nombre:");
        lblNacionalidad.setText("Nacionalidad:");

        btnNuevo.setText("Nuevo");
        btnNuevo.addActionListener(evt -> accionNuevo());

        btnGuardar.setText("Guardar");
        btnGuardar.addActionListener(evt -> accionGuardar());

        btnActualizar.setText("Actualizar");
        btnActualizar.addActionListener(evt -> accionActualizar());

        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(evt -> accionEliminar());

        btnListar.setText("Listar");
        btnListar.addActionListener(evt -> listar());

        tblAutores.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {"ID","Nombre","Nacionalidad"}
        ));
        tblAutores.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        scroll.setViewportView(tblAutores);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
           layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
           .addGroup(layout.createSequentialGroup()
               .addGap(20,20,20)
               .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                   .addComponent(scroll)
                   .addGroup(layout.createSequentialGroup()
                       .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                           .addComponent(lblNombre)
                           .addComponent(lblNacionalidad))
                       .addGap(10,10,10)
                       .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                           .addComponent(txtNacionalidad, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                           .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))
                       .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 30, Short.MAX_VALUE)
                       .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                           .addComponent(btnNuevo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                           .addComponent(btnGuardar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                           .addComponent(btnActualizar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                           .addComponent(btnEliminar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                           .addComponent(btnListar, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))))
               .addGap(20,20,20))
        );
        layout.setVerticalGroup(
           layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
           .addGroup(layout.createSequentialGroup()
               .addGap(15,15,15)
               .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                   .addComponent(lblNombre)
                   .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                   .addComponent(btnNuevo))
               .addGap(10,10,10)
               .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                   .addComponent(lblNacionalidad)
                   .addComponent(txtNacionalidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                   .addComponent(btnGuardar))
               .addGap(10,10,10)
               .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                   .addComponent(btnActualizar)
                   .addComponent(btnEliminar)
                   .addComponent(btnListar))
               .addGap(15,15,15)
               .addComponent(scroll, javax.swing.GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE)
               .addGap(15,15,15))
        );

        pack();
    }

    private void accionNuevo() {
        txtNombre.setText("");
        txtNacionalidad.setText("");
        txtNombre.requestFocus();
    }

    private void accionGuardar() {
        try {
            String nombre = txtNombre.getText().trim();
            String nac = txtNacionalidad.getText().trim();
            if (nombre.isEmpty()) {
                JOptionPane.showMessageDialog(this, "El nombre es obligatorio", "Atención", JOptionPane.WARNING_MESSAGE);
                return;
            }
            Autor a = new Autor();
            a.setNombre(nombre);
            a.setNacionalidad(nac);
            service.insertar(a);
            listar();
            JOptionPane.showMessageDialog(this, "Autor guardado");
            accionNuevo();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al guardar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void accionActualizar() {
        try {
            int fila = tblAutores.getSelectedRow();
            if (fila < 0) {
                JOptionPane.showMessageDialog(this, "Seleccione un autor de la tabla", "Atención", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int id = (int) modelo.getValueAt(fila, 0);
            String nombre = txtNombre.getText().trim();
            String nac = txtNacionalidad.getText().trim();
            Autor a = new Autor();
            a.setId(id);
            a.setNombre(nombre);
            a.setNacionalidad(nac);
            service.actualizar(a);
            listar();
            JOptionPane.showMessageDialog(this, "Autor actualizado");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al actualizar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void accionEliminar() {
        try {
            int fila = tblAutores.getSelectedRow();
            if (fila < 0) {
                JOptionPane.showMessageDialog(this, "Seleccione un autor de la tabla", "Atención", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int id = (int) modelo.getValueAt(fila, 0);
            int r = JOptionPane.showConfirmDialog(this, "¿Eliminar autor seleccionado?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (r == JOptionPane.YES_OPTION) {
                service.eliminar(id);
                listar();
                JOptionPane.showMessageDialog(this, "Autor eliminado");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al eliminar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void listar() {
        try {
            modelo.setRowCount(0);
            List<Autor> lista = service.listar();
            for (Autor a : lista) {
                modelo.addRow(new Object[]{a.getId(), a.getNombre(), a.getNacionalidad()});
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al listar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }
}
