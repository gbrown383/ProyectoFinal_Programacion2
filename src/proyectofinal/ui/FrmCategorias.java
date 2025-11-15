package proyectofinal.ui;

import proyectofinal.model.Categoria;
import proyectofinal.service.CategoriaService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class FrmCategorias extends javax.swing.JFrame {

    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnListar;
    private javax.swing.JButton btnNuevo;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JScrollPane scroll;
    private javax.swing.JTable tblCategorias;
    private javax.swing.JTextField txtNombre;

    private final CategoriaService service = new CategoriaService();
    private DefaultTableModel modelo;

    public FrmCategorias() {
        initComponents();
        setLocationRelativeTo(null);
        modelo = new DefaultTableModel(new String[]{"ID","Nombre"}, 0);
        tblCategorias.setModel(modelo);
        listar();
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {
        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        btnNuevo = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnListar = new javax.swing.JButton();
        scroll = new javax.swing.JScrollPane();
        tblCategorias = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Categorías");

        lblNombre.setText("Nombre:");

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

        tblCategorias.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {"ID","Nombre"}
        ));
        tblCategorias.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        scroll.setViewportView(tblCategorias);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
           layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
           .addGroup(layout.createSequentialGroup()
               .addGap(20,20,20)
               .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                   .addComponent(scroll)
                   .addGroup(layout.createSequentialGroup()
                       .addComponent(lblNombre)
                       .addGap(10,10,10)
                       .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                   .addComponent(btnGuardar)
                   .addComponent(btnActualizar)
                   .addComponent(btnEliminar)
                   .addComponent(btnListar))
               .addGap(15,15,15)
               .addComponent(scroll, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
               .addGap(15,15,15))
        );

        pack();
    }

    private void accionNuevo() {
        txtNombre.setText("");
        txtNombre.requestFocus();
    }

    private void accionGuardar() {
        try {
            String nombre = txtNombre.getText().trim();
            if (nombre.isEmpty()) {
                JOptionPane.showMessageDialog(this, "El nombre es obligatorio", "Atención", JOptionPane.WARNING_MESSAGE);
                return;
            }
            Categoria c = new Categoria();
            c.setNombre(nombre);
            service.insertar(c);
            listar();
            JOptionPane.showMessageDialog(this, "Categoría guardada");
            accionNuevo();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al guardar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void accionActualizar() {
        try {
            int fila = tblCategorias.getSelectedRow();
            if (fila < 0) {
                JOptionPane.showMessageDialog(this, "Seleccione una categoría de la tabla", "Atención", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int id = (int) modelo.getValueAt(fila, 0);
            String nombre = txtNombre.getText().trim();
            Categoria c = new Categoria();
            c.setId(id);
            c.setNombre(nombre);
            service.actualizar(c);
            listar();
            JOptionPane.showMessageDialog(this, "Categoría actualizada");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al actualizar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void accionEliminar() {
        try {
            int fila = tblCategorias.getSelectedRow();
            if (fila < 0) {
                JOptionPane.showMessageDialog(this, "Seleccione una categoría de la tabla", "Atención", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int id = (int) modelo.getValueAt(fila, 0);
            int r = JOptionPane.showConfirmDialog(this, "¿Eliminar categoría seleccionada?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (r == JOptionPane.YES_OPTION) {
                service.eliminar(id);
                listar();
                JOptionPane.showMessageDialog(this, "Categoría eliminada");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al eliminar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void listar() {
        try {
            modelo.setRowCount(0);
            List<Categoria> lista = service.listar();
            for (Categoria c : lista) {
                modelo.addRow(new Object[]{c.getId(), c.getNombre()});
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al listar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }
}
