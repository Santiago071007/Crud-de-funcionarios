import java.awt.*;
import java.sql.*;
import java.util.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Ventana extends JFrame {

    private JTextField txtNombre, txtApellido, txtCorreo, txtTelefono, txtPassword;
    private JComboBox<String> comboCargo, comboDepartamento, comboRol;

    private JTable tabla;
    private DefaultTableModel modelo;

    private FuncionarioDAO dao;
    private Connection conn;

    private Funcionario usuarioLogueado;
    private String token; // 🔐 TOKEN

    private Map<String, Integer> mapCargo = new HashMap<>();
    private Map<String, Integer> mapDepartamento = new HashMap<>();

    private JButton btnGuardar, btnActualizar, btnEliminar, btnListar;

    // 🔥 CONSTRUCTOR CORRECTO
    public Ventana(Funcionario usuario, String token) {

        this.usuarioLogueado = usuario;
        this.token = token;

        setTitle("CRUD Funcionarios");
        setSize(750, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        try {
            conn = Conexion.conectar();
            dao = new FuncionarioDAOImpl(conn);
        } catch (Exception e) {
            e.printStackTrace();
        }

        // FORMULARIO
        JPanel panel = new JPanel(new GridLayout(8, 2));

        txtNombre = new JTextField();
        txtApellido = new JTextField();
        txtCorreo = new JTextField();
        txtTelefono = new JTextField();
        txtPassword = new JTextField();

        comboRol = new JComboBox<>();
        comboRol.addItem("administrador");
        comboRol.addItem("docente");

        comboCargo = new JComboBox<>();
        comboDepartamento = new JComboBox<>();

        panel.add(new JLabel("Nombre:")); panel.add(txtNombre);
        panel.add(new JLabel("Apellido:")); panel.add(txtApellido);
        panel.add(new JLabel("Correo:")); panel.add(txtCorreo);
        panel.add(new JLabel("Teléfono:")); panel.add(txtTelefono);
        panel.add(new JLabel("Cargo:")); panel.add(comboCargo);
        panel.add(new JLabel("Departamento:")); panel.add(comboDepartamento);
        panel.add(new JLabel("Contraseña:")); panel.add(txtPassword);
        panel.add(new JLabel("Rol:")); panel.add(comboRol);

        add(panel, BorderLayout.NORTH);

        // TABLA
        modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("Nombre");
        modelo.addColumn("Apellido");

        tabla = new JTable(modelo);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        // BOTONES
        JPanel botones = new JPanel();

        btnGuardar = new JButton("Guardar");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");
        btnListar = new JButton("Listar");

        botones.add(btnGuardar);
        botones.add(btnActualizar);
        botones.add(btnEliminar);
        botones.add(btnListar);

        add(botones, BorderLayout.SOUTH);

        // EVENTOS
        btnGuardar.addActionListener(e -> guardar());
        btnActualizar.addActionListener(e -> actualizar());
        btnEliminar.addActionListener(e -> eliminar());
        btnListar.addActionListener(e -> listar());

        cargarCombos();
        listar();

        // 🔐 ROLES UI
        aplicarPermisos();

        setVisible(true);
    }

    // 🔐 CONTROL DE ROLES
    private void aplicarPermisos() {

        if (usuarioLogueado.getRol().equals("docente")) {

            btnGuardar.setEnabled(false);
            btnActualizar.setEnabled(false);
            btnEliminar.setEnabled(false);
        }
    }

    // COMBOS
    private void cargarCombos() {
        try {
            Statement st = conn.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM cargo");
            while (rs.next()) {
                comboCargo.addItem(rs.getString("nombre"));
                mapCargo.put(rs.getString("nombre"), rs.getInt("id"));
            }

            rs = st.executeQuery("SELECT * FROM departamento");
            while (rs.next()) {
                comboDepartamento.addItem(rs.getString("nombre"));
                mapDepartamento.put(rs.getString("nombre"), rs.getInt("id"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // CRUD
    private void guardar() {
        try {
            Funcionario f = new Funcionario();

            f.setNombre(txtNombre.getText());
            f.setApellido(txtApellido.getText());
            f.setCorreo(txtCorreo.getText());
            f.setTelefono(txtTelefono.getText());

            f.setIdCargo(mapCargo.get(comboCargo.getSelectedItem()));
            f.setIdDepartamento(mapDepartamento.get(comboDepartamento.getSelectedItem()));

            f.setPassword(txtPassword.getText());
            f.setRol(comboRol.getSelectedItem().toString());

            dao.insertar(f);

            JOptionPane.showMessageDialog(this, "Guardado");
            listar();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void listar() {

        modelo.setRowCount(0);

        List<Funcionario> lista = dao.listar();

        for (Funcionario f : lista) {
            modelo.addRow(new Object[]{
                    f.getId(),
                    f.getNombre(),
                    f.getApellido()
            });
        }
    }

    private void eliminar() {
        try {
            int fila = tabla.getSelectedRow();
            int id = (int) modelo.getValueAt(fila, 0);

            dao.eliminar(id);

            JOptionPane.showMessageDialog(this, "Eliminado");
            listar();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void actualizar() {
        try {
            int fila = tabla.getSelectedRow();
            int id = (int) modelo.getValueAt(fila, 0);

            Funcionario f = new Funcionario();

            f.setId(id);
            f.setNombre(txtNombre.getText());
            f.setApellido(txtApellido.getText());
            f.setCorreo(txtCorreo.getText());
            f.setTelefono(txtTelefono.getText());

            f.setIdCargo(mapCargo.get(comboCargo.getSelectedItem()));
            f.setIdDepartamento(mapDepartamento.get(comboDepartamento.getSelectedItem()));

            f.setPassword(txtPassword.getText());
            f.setRol(comboRol.getSelectedItem().toString());

            dao.actualizar(f);

            JOptionPane.showMessageDialog(this, "Actualizado");
            listar();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}