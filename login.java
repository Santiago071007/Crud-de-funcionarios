import java.awt.GridLayout;
import java.sql.Connection;
import javax.swing.*;

public class login extends JFrame {

    private JTextField txtCorreo;
    private JPasswordField txtPassword;

    public login() {

        setTitle("Inicio de Sesión");
        setSize(300, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(3, 2));

        txtCorreo = new JTextField();
        txtPassword = new JPasswordField();

        JButton btnIngresar = new JButton("Ingresar");

        add(new JLabel("Correo:"));
        add(txtCorreo);

        add(new JLabel("Contraseña:"));
        add(txtPassword);

        add(new JLabel());
        add(btnIngresar);

        btnIngresar.addActionListener(e -> ingresar());

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void ingresar() {

        try {

            Connection conn = Conexion.conectar();

            FuncionarioDAO dao = new FuncionarioDAOImpl(conn);

            String correo = txtCorreo.getText();
            String password = String.valueOf(txtPassword.getPassword());

            Funcionario usuario = dao.login(correo, password);

            if (usuario != null) {

                // 🔐 GENERAR TOKEN
                String token = TokenService.generarToken(usuario);

                JOptionPane.showMessageDialog(
                        this,
                        "Bienvenido " + usuario.getNombre() +
                                "\nRol: " + usuario.getRol() +
                                "\nTOKEN: " + token);

                System.out.println("TOKEN GENERADO: " + token);

                dispose();

                new Ventana(usuario, token);

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Correo o contraseña incorrectos");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}