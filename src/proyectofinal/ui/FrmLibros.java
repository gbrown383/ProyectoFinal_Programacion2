package proyectofinal.ui;

import proyectofinal.model.Libro;
import proyectofinal.model.Autor;
import proyectofinal.model.Categoria;
import proyectofinal.service.LibroService;
import proyectofinal.service.AutorService;
import proyectofinal.service.CategoriaService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class FrmLibros extends javax.swing.JFrame {

    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnListar;
    private javax.swing.JButton btnNuevo;
    private javax.swing.JComboBox<Autor> cmbAutor;
    private javax.swing.JComboBox<Categoria> cmbCategoria;
    private javax.swing.JLabel lblAnio;
    private javax.swing.JLabel lblAutor;
    private javax.swing.JLabel lblCategoria;
    private javax.swing.JLabel lblStock;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JScrollPane scroll;
    private javax.swing.JTable tblLibros;
    private javax.swing.JTextField txtAnio;
    private javax.swing.JTextField txtStock;
    private javax.swing.JTextField txtTitulo;

    private final LibroService libroService = new LibroService();
    private final AutorService autorService = new AutorService();
    private final CategoriaService categoriaService = new CategoriaService();
    private DefaultTableModel modelo;

    public FrmLibros() {
        initComponents();
        setLocationRelativeTo(null);
        modelo = new DefaultTableModel(new String[]{"ID","Título","Autor","Categoría","Año","Stock"}, 0);
        tblLibros.setModel(modelo);
        cargarCombos();
        listar();
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {
        lblTitulo = new javax.swing.JLabel();
        txtTitulo = new javax.swing.JTextField();
        lblAutor = new javax.swing.JLabel();
        cmbAutor = new javax.swing.JComboBox<>();
        lblCategoria = new javax.swing.JLabel();
        cmbCategoria = new javax.swing.JComboBox<>();
        lblAnio = new javax.swing.JLabel();
        txtAnio = new javax.swing.JTextField();
        lblStock = new javax.swing.JLabel();
        txtStock = new javax.swing.JTextField();
        btnNuevo = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnListar = new javax.swing.JButton();
        scroll = new javax.swing.JScrollPane();
        tblLibros = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Libros");

        lblTitulo.setText("Título:");
        lblAutor.setText("Autor:");
        lblCategoria.setText("Categoría:");
        lblAnio.setText("Año:");
        lblStock.setText("Stock:");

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

        tblLibros.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {"ID","Título","Autor","Categoría","Año","Stock"}
        ));
        tblLibros.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        scroll.setViewportView(tblLibros);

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
                           .addComponent(lblTitulo)
                           .addComponent(lblAutor)
                           .addComponent(lblCategoria)
                           .addComponent(lblAnio)
                           .addComponent(lblStock))
                       .addGap(10,10,10)
                       .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                           .addComponent(txtTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                           .addComponent(cmbAutor, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                           .addComponent(cmbCategoria, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                           .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                               .addComponent(txtAnio, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                               .addComponent(txtStock, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)))
                       .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 30, Short.MAX_VALUE)
                       .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                           .addComponent(btnNuevo, javax.swing.GroupLayout.DEFAULT_SIZE, 100, Short.MAX_VALUE)
                           .addComponent(btnGuardar, javax.swing.GroupLayout.DEFAULT_SIZE, 100, Short.MAX_VALUE)
                           .addComponent(btnActualizar, javax.swing.GroupLayout.DEFAULT_SIZE, 100, Short.MAX_VALUE)
                           .addComponent(btnEliminar, javax.swing.GroupLayout.DEFAULT_SIZE, 100, Short.MAX_VALUE)
                           .addComponent(btnListar, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))))
               .addGap(20,20,20))
        );
        layout.setVerticalGroup(
           layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
           .addGroup(layout.createSequentialGroup()
               .addGap(15,15,15)
               .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                   .addComponent(lblTitulo)
                   .addComponent(txtTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                   .addComponent(btnNuevo))
               .addGap(8,8,8)
               .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                   .addComponent(lblAutor)
                   .addComponent(cmbAutor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                   .addComponent(btnGuardar))
               .addGap(8,8,8)
               .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                   .addComponent(lblCategoria)
                   .addComponent(cmbCategoria, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                   .addComponent(btnActualizar))
               .addGap(8,8,8)
               .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                   .addComponent(lblAnio)
                   .addComponent(txtAnio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                   .addComponent(btnEliminar))
               .addGap(8,8,8)
               .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                   .addComponent(lblStock)
                   .addComponent(txtStock, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                   .addComponent(btnListar))
               .addGap(12,12,12)
               .addComponent(scroll, javax.swing.GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE)
               .addGap(15,15,15))
        );

        pack();
    }

    private void cargarCombos() {
        try {
            cmbAutor.removeAllItems();
            List<Autor> autores = autorService.listar();
            for (Autor a : autores) cmbAutor.addItem(a);

            cmbCategoria.removeAllItems();
            List<Categoria> categorias = categoriaService.listar();
            for (Categoria c : categorias) cmbCategoria.addItem(c);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al cargar combos: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void accionNuevo() {
        txtTitulo.setText("");
        txtAnio.setText("");
        txtStock.setText("");
        if (cmbAutor.getItemCount()>0) cmbAutor.setSelectedIndex(0);
        if (cmbCategoria.getItemCount()>0) cmbCategoria.setSelectedIndex(0);
    }

    private void accionGuardar() {
        try {
            String titulo = txtTitulo.getText().trim();
            Autor aSel = (Autor) cmbAutor.getSelectedItem();
            Categoria cSel = (Categoria) cmbCategoria.getSelectedItem();
            if (titulo.isEmpty()) { JOptionPane.showMessageDialog(this, "Título requerido"); return; }
            if (aSel==null || cSel==null) { JOptionPane.showMessageDialog(this, "Seleccione autor y categoría"); return; }
            Libro l = new Libro();
            l.setTitulo(titulo);
            l.setAutor(aSel);
            l.setCategoria(cSel);
            l.setAnio(Integer.parseInt(txtAnio.getText().trim().isEmpty() ? "0" : txtAnio.getText().trim()));
            l.setStock(Integer.parseInt(txtStock.getText().trim().isEmpty() ? "0" : txtStock.getText().trim()));
            libroService.insertar(l);
            listar();
            JOptionPane.showMessageDialog(this, "Libro guardado");
            accionNuevo();
        } catch (NumberFormatException nf) {
            JOptionPane.showMessageDialog(this, "Año y stock deben ser números", "Atención", JOptionPane.WARNING_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al guardar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void accionActualizar() {
        try {
            int fila = tblLibros.getSelectedRow();
            if (fila < 0) { JOptionPane.showMessageDialog(this, "Seleccione un libro"); return; }
            int id = (int) modelo.getValueAt(fila, 0);
            String titulo = txtTitulo.getText().trim();
            Autor aSel = (Autor) cmbAutor.getSelectedItem();
            Categoria cSel = (Categoria) cmbCategoria.getSelectedItem();
            Libro l = new Libro();
            l.setId(id);
            l.setTitulo(titulo);
            l.setAutor(aSel);
            l.setCategoria(cSel);
            l.setAnio(Integer.parseInt(txtAnio.getText().trim().isEmpty() ? "0" : txtAnio.getText().trim()));
            l.setStock(Integer.parseInt(txtStock.getText().trim().isEmpty() ? "0" : txtStock.getText().trim()));
            libroService.actualizar(l);
            listar();
            JOptionPane.showMessageDialog(this, "Libro actualizado");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al actualizar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void accionEliminar() {
        try {
            int fila = tblLibros.getSelectedRow();
            if (fila < 0) { JOptionPane.showMessageDialog(this, "Seleccione un libro"); return; }
            int id = (int) modelo.getValueAt(fila, 0);
            int r = JOptionPane.showConfirmDialog(this, "¿Eliminar libro seleccionado?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (r == JOptionPane.YES_OPTION) {
                libroService.eliminar(id);
                listar();
                JOptionPane.showMessageDialog(this, "Libro eliminado");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al eliminar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void listar() {
        try {
            modelo.setRowCount(0);
            List<Libro> lista = libroService.listar();
            for (Libro l : lista) {
                modelo.addRow(new Object[]{
                    l.getId(),
                    l.getTitulo(),
                    l.getAutor() != null ? l.getAutor().getNombre() : "",
                    l.getCategoria() != null ? l.getCategoria().getNombre() : "",
                    l.getAnio(),
                    l.getStock()
                });
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al listar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }
}
