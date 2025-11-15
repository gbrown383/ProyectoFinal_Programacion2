package UI;

import MODELO.Libro;
import DAO.LibroDAOImpl;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class frmLibros extends JFrame {
    private JTable tblLibros;
    private JButton btnFavorito;

    public frmLibros() {
        setTitle("CRUD Libros");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        tblLibros = new JTable();
        btnFavorito = new JButton("Agregar/Quitar Favorito");

        btnFavorito.addActionListener(e -> toggleFavorito());

        add(new JScrollPane(tblLibros), "Center");
        add(btnFavorito, "South");

        cargarTabla();
    }

    private void cargarTabla() {
        String[] columnas = {"ID", "Título", "Autor", "Destacado"};
        DefaultTableModel model = new DefaultTableModel(columnas, 0);
        LibroDAOImpl dao = new LibroDAOImpl();
        for (Libro l : dao.listarTodos()) {
            model.addRow(new Object[]{l.getId(), l.getTitulo(), l.getAutor(), l.isDestacado() ? "Sí" : "No"});
        }
        tblLibros.setModel(model);
    }

    private void toggleFavorito() {
        int fila = tblLibros.getSelectedRow();
        if(fila != -1) {
            int id = (int) tblLibros.getValueAt(fila, 0);
            String estado = (String) tblLibros.getValueAt(fila, 3);
            LibroDAOImpl dao = new LibroDAOImpl();
            if(estado.equals("Sí")) dao.quitarFavorito(id);
            else dao.marcarFavorito(id);
            cargarTabla();
        } else {
            JOptionPane.showMessageDialog(this, "Seleccione un libro");
        }
    }

    public static void main(String[] args) {
        new frmLibros().setVisible(true);
    }
}