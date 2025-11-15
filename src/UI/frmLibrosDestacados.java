package UI;

import MODELO.Libro;
import DAO.LibroDAOImpl;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class frmLibrosDestacados extends JFrame {
    private JTable tblDestacados;
    private JButton btnQuitarFavorito;

    public frmLibrosDestacados() {
        setTitle("Libros Destacados");
        setSize(600, 400);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        tblDestacados = new JTable();
        btnQuitarFavorito = new JButton("Quitar de Favoritos");

        btnQuitarFavorito.addActionListener(e -> quitarFavorito());

        add(new JScrollPane(tblDestacados), "Center");
        add(btnQuitarFavorito, "South");

        cargarTabla();
    }

    private void cargarTabla() {
        String[] columnas = {"ID", "Título", "Autor"};
        DefaultTableModel model = new DefaultTableModel(columnas, 0);
        LibroDAOImpl dao = new LibroDAOImpl();
        for(Libro l : dao.listarDestacados()) {
            model.addRow(new Object[]{l.getId(), l.getTitulo(), l.getAutor()});
        }
        tblDestacados.setModel(model);
    }

    private void quitarFavorito() {
        int fila = tblDestacados.getSelectedRow();
        if(fila != -1) {
            int id = (int) tblDestacados.getValueAt(fila, 0);
            LibroDAOImpl dao = new LibroDAOImpl();
            dao.quitarFavorito(id);
            cargarTabla();
        } else {
            JOptionPane.showMessageDialog(this, "Seleccione un libro");
        }
    }
}