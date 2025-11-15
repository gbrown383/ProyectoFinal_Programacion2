package proyectofinal.ui;

import javax.swing.*;
import proyectofinal.service.UsuarioService;
import proyectofinal.model.Usuario;

/**
 * FrmLogin.java
 * Formulario de Login totalmente funcional, sin depender del .form de NetBeans
 */
public class FrmLogin extends JFrame {

    // Componentes
    private JLabel lblUsuario;
    private JLabel lblPassword;
    private JTextField txtUsuario;
    private JPasswordField txtPassword;
    private JButton btnIngresar;
    private JButton btnSalir;

    private final UsuarioService usuarioService = new UsuarioService();

    public FrmLogin() {
        initComponents();
        setLocationRelativeTo(null); // Centrar ventana
    }

    private void initComponents() {
        // Crear componentes
        lblUsuario = new JLabel("Usuario:");
        lblPassword = new JLabel("Contraseña:");
        txtUsuario = new JTextField();
        txtPassword = new JPasswordField();
        btnIngresar = new JButton("Iniciar sesión");
        btnSalir = new JButton("Salir");

        // Configurar JFrame
        setTitle("Login");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(400, 220);
        setLayout(null);

        // Posicionar componentes
        lblUsuario.setBounds(30, 30, 100, 25);
        txtUsuario.setBounds(140, 30, 200, 25);

        lblPassword.setBounds(30, 70, 100, 25);
        txtPassword.setBounds(140, 70, 200, 25);

        btnIngresar.setBounds(140, 120, 120, 30);
        btnSalir.setBounds(260, 120, 80, 30);

        // Agregar al JFrame
        add(lblUsuario);
        add(txtUsuario);
        add(lblPassword);
        add(txtPassword);
        add(btnIngresar);
        add(btnSalir);

        // Eventos
        btnIngresar.addActionListener(e -> btnIngresarActionPerformed());
        btnSalir.addActionListener(e -> System.exit(0));
    }

    // Acción del botón Ingresar
    private void btnIngresarActionPerformed() {
        try {
            String usuario = txtUsuario.getText().trim();
            String password = new String(txtPassword.getPassword());

            if (usuario.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese usuario y contraseña", "Atención", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Usuario u = usuarioService.login(usuario, password);

            if (u != null) {
                JOptionPane.showMessageDialog(this, "Bienvenido: " + u.getUsername());
                FrmMenuPrincipal menu = new FrmMenuPrincipal();
                menu.setVisible(true);
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    // Main
    public static void main(String[] args) {
        // Look & Feel (opcional)
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            // usar Look & Feel por defecto
        }

        SwingUtilities.invokeLater(() -> new FrmLogin().setVisible(true));
    }
}
