package proyectofinal.ui;

import proyectofinal.model.AcercaDe;
import proyectofinal.service.AcercaDeService;
import javax.swing.*;
import java.io.File;
import java.util.Date;

public class FrmAcercaDe extends javax.swing.JFrame {

    private javax.swing.JButton btnCargarFoto;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JLabel lblCarne;
    private javax.swing.JLabel lblFoto;
    private javax.swing.JLabel lblFecha;
    private javax.swing.JLabel lblNombres;
    private javax.swing.JLabel lblNumeroCarne;
    private javax.swing.JLabel lblProyecto;
    private javax.swing.JLabel lblVersion;
    private javax.swing.JTextField txtCarne;
    private javax.swing.JTextField txtFecha;
    private javax.swing.JTextField txtNombres;
    private javax.swing.JTextField txtNumeroCarne;
    private javax.swing.JTextField txtProyecto;
    private javax.swing.JTextField txtVersion;

    private final AcercaDeService service = new AcercaDeService();
    private String rutaFoto = "";

    public FrmAcercaDe() {
        initComponents();
        setLocationRelativeTo(null);
        cargarDatos();
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {
        lblCarne = new javax.swing.JLabel();
        txtCarne = new javax.swing.JTextField();
        lblNombres = new javax.swing.JLabel();
        txtNombres = new javax.swing.JTextField();
        lblNumeroCarne = new javax.swing.JLabel();
        txtNumeroCarne = new javax.swing.JTextField();
        lblProyecto = new javax.swing.JLabel();
        txtProyecto = new javax.swing.JTextField();
        lblVersion = new javax.swing.JLabel();
        txtVersion = new javax.swing.JTextField();
        lblFecha = new javax.swing.JLabel();
        txtFecha = new javax.swing.JTextField();
        lblFoto = new javax.swing.JLabel();
        btnCargarFoto = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Acerca de");

        lblCarne.setText("Carné:");
        lblNombres.setText("Nombres:");
        lblNumeroCarne.setText("Número de carné:");
        lblProyecto.setText("Proyecto:");
        lblVersion.setText("Versión:");
        lblFecha.setText("Fecha:");

        lblFoto.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblFoto.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        lblFoto.setText("Foto");
        lblFoto.setPreferredSize(new java.awt.Dimension(150,150));

        btnCargarFoto.setText("Cargar Foto");
        btnCargarFoto.addActionListener(evt -> cargarFoto());

        btnGuardar.setText("Guardar");
        btnGuardar.addActionListener(evt -> guardarDatos());

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
           layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
           .addGroup(layout.createSequentialGroup()
               .addGap(20,20,20)
               .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                   .addGroup(layout.createSequentialGroup()
                       .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                           .addComponent(lblCarne)
                           .addComponent(lblNombres)
                           .addComponent(lblNumeroCarne)
                           .addComponent(lblProyecto)
                           .addComponent(lblVersion)
                           .addComponent(lblFecha))
                       .addGap(10,10,10)
                       .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                           .addComponent(txtCarne, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                           .addComponent(txtNombres, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                           .addComponent(txtNumeroCarne, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                           .addComponent(txtProyecto, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                           .addComponent(txtVersion, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                           .addComponent(txtFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)))
                   .addGroup(layout.createSequentialGroup()
                       .addComponent(btnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                       .addGap(10,10,10)
                       .addComponent(btnCargarFoto)))
               .addGap(20,20,20)
               .addComponent(lblFoto, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
               .addGap(20,20,20))
        );
        layout.setVerticalGroup(
           layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
           .addGroup(layout.createSequentialGroup()
               .addGap(15,15,15)
               .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                   .addComponent(lblCarne)
                   .addComponent(txtCarne, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                   .addComponent(lblFoto, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
               .addGap(8,8,8)
               .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                   .addComponent(lblNombres)
                   .addComponent(txtNombres, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
               .addGap(8,8,8)
               .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                   .addComponent(lblNumeroCarne)
                   .addComponent(txtNumeroCarne, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
               .addGap(8,8,8)
               .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                   .addComponent(lblProyecto)
                   .addComponent(txtProyecto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
               .addGap(8,8,8)
               .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                   .addComponent(lblVersion)
                   .addComponent(txtVersion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
               .addGap(8,8,8)
               .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                   .addComponent(lblFecha)
                   .addComponent(txtFecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                   .addComponent(btnGuardar)
                   .addComponent(btnCargarFoto))
               .addContainerGap(20, Short.MAX_VALUE))
        );

        pack();
    }

    private void cargarDatos() {
        try {
            AcercaDe a = service.obtener();
            if (a != null) {
                txtCarne.setText(a.getCarne());
                txtNombres.setText(a.getNombres());
                txtNumeroCarne.setText(a.getNumeroCarne());
                txtProyecto.setText(a.getProyecto());
                txtVersion.setText(a.getVersion());
                txtFecha.setText(a.getFecha() != null ? a.getFecha().toString() : "");
                rutaFoto = a.getFotoPath() != null ? a.getFotoPath() : "";
                if (!rutaFoto.isEmpty()) {
                    lblFoto.setIcon(new ImageIcon(rutaFoto));
                    lblFoto.setText("");
                }
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al cargar datos: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void cargarFoto() {
        JFileChooser fc = new JFileChooser();
        fc.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Imágenes", "jpg","jpeg","png"));
        int r = fc.showOpenDialog(this);
        if (r == JFileChooser.APPROVE_OPTION) {
            File f = fc.getSelectedFile();
            rutaFoto = f.getAbsolutePath();
            lblFoto.setIcon(new ImageIcon(rutaFoto));
            lblFoto.setText("");
        }
    }

    private void guardarDatos() {
        try {
            AcercaDe a = new AcercaDe();
            a.setCarne(txtCarne.getText().trim());
            a.setNombres(txtNombres.getText().trim());
            a.setNumeroCarne(txtNumeroCarne.getText().trim());
            a.setProyecto(txtProyecto.getText().trim());
            a.setVersion(txtVersion.getText().trim());
            a.setFotoPath(rutaFoto);
            a.setFecha(new java.sql.Date(new Date().getTime()));
            service.actualizar(a);
            JOptionPane.showMessageDialog(this, "Datos actualizados");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al guardar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }
}
