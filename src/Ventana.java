import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Ventana extends JFrame {

    private JTextField txtNombre, txtApellido, txtCorreo, txtTelefono;
    private JComboBox<String> comboCargo, comboDepartamento;
    private JTable tabla;
    private DefaultTableModel modelo;
    private FuncionarioDAO dao;
    private Connection conn;

    private Map<String, Integer> mapCargo = new HashMap<>();
    private Map<String, Integer> mapDepartamento = new HashMap<>();

    public Ventana() {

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

        // Formulario
        JPanel panel = new JPanel(new GridLayout(6, 2));

        txtNombre = new JTextField();
        txtApellido = new JTextField();
        txtCorreo = new JTextField();
        txtTelefono = new JTextField();

        comboCargo = new JComboBox<>();
        comboDepartamento = new JComboBox<>();

        panel.add(new JLabel("Nombre:")); panel.add(txtNombre);
        panel.add(new JLabel("Apellido:")); panel.add(txtApellido);
        panel.add(new JLabel("Correo:")); panel.add(txtCorreo);
        panel.add(new JLabel("Teléfono:")); panel.add(txtTelefono);
        panel.add(new JLabel("Cargo:")); panel.add(comboCargo);
        panel.add(new JLabel("Departamento:")); panel.add(comboDepartamento);

        add(panel, BorderLayout.NORTH);

        // Tabla
        modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("Nombre");
        modelo.addColumn("Apellido");

        tabla = new JTable(modelo);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        // Botones de la app
        JPanel botones = new JPanel();

        JButton btnGuardar = new JButton("Guardar");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnListar = new JButton("Listar");

        botones.add(btnGuardar);
        botones.add(btnActualizar);
        botones.add(btnEliminar);
        botones.add(btnListar);

        add(botones, BorderLayout.SOUTH);

        // procesos en la app
        btnGuardar.addActionListener(e -> guardar());
        btnListar.addActionListener(e -> listar());
        btnEliminar.addActionListener(e -> eliminar());
        btnActualizar.addActionListener(e -> actualizar());

        // carga la lista de cargo y departamento para seleccionar en el formulario
        cargarCombos();
        listar();

        // Sirve para editar o visualizar datos
        tabla.getSelectionModel().addListSelectionListener(e -> {
            int fila = tabla.getSelectedRow();

            if (fila >= 0) {
                txtNombre.setText(modelo.getValueAt(fila, 1).toString());
                txtApellido.setText(modelo.getValueAt(fila, 2).toString());
            }
        });

        setVisible(true);
    }

    private void cargarCombos() {
        try {
            Statement st = conn.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM cargo");
            while (rs.next()) {
                String nombre = rs.getString("nombre");
                int id = rs.getInt("id");

                comboCargo.addItem(nombre);
                mapCargo.put(nombre, id);
            }

            rs = st.executeQuery("SELECT * FROM departamento");
            while (rs.next()) {
                String nombre = rs.getString("nombre");
                int id = rs.getInt("id");

                comboDepartamento.addItem(nombre);
                mapDepartamento.put(nombre, id);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void guardar() {
        try {
            Funcionario f = new Funcionario();
            f.setNombre(txtNombre.getText());
            f.setApellido(txtApellido.getText());
            f.setCorreo(txtCorreo.getText());
            f.setTelefono(txtTelefono.getText());

            f.setIdCargo(mapCargo.get(comboCargo.getSelectedItem()));
            f.setIdDepartamento(mapDepartamento.get(comboDepartamento.getSelectedItem()));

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

            dao.actualizar(f);
            JOptionPane.showMessageDialog(this, "Actualizado");
            listar();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}