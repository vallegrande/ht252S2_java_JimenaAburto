package view;

import controller.EquipoController;
import model.Equipo;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.util.List;

public class FormEquipos extends JFrame {

    private JTable tablaEquipos;
    private JTextField txtCodigo, txtRam, txtFechaMant, txtAlmacenamiento, txtRegistro;
    private JComboBox<String> cbMarca, cbSO, cbTipo, cbModelo, cbEstado;
    private JTextField tfMarca, tfModelo; // Campos internos de los combos

    private final EquipoController controller = new EquipoController();

    public FormEquipos() {
        setTitle("Gestión de Equipos");
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        initComponentes();
        cargarTabla();
    }

    private void initComponentes() {
        Font labelFont = new Font("Arial", Font.BOLD, 14);

        // ---------- CÓDIGO ----------
        JLabel lbl1 = new JLabel("Código:");
        lbl1.setBounds(20, 20, 120, 25);
        lbl1.setFont(labelFont);
        add(lbl1);

        txtCodigo = new JTextField();
        txtCodigo.setBounds(160, 20, 200, 25);
        add(txtCodigo);

        // ---------- MARCA ----------
        JLabel lbl2 = new JLabel("Marca:");
        lbl2.setBounds(20, 60, 120, 25);
        lbl2.setFont(labelFont);
        add(lbl2);

        cbMarca = new JComboBox<>(new String[]{"HP", "Lenovo", "Dell", "Apple", "Asus", "Acer", "MSI", "Huawei", "Microsoft"});
        cbMarca.setEditable(true);
        cbMarca.setBounds(160, 60, 200, 25);
        add(cbMarca);

        tfMarca = (JTextField) cbMarca.getEditor().getEditorComponent();
        tfMarca.setText("Escriba su marca...");
        tfMarca.setForeground(Color.GRAY);
        tfMarca.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (tfMarca.getText().equals("Escriba su marca...")) {
                    tfMarca.setText("");
                    tfMarca.setForeground(Color.BLACK);
                }
            }
            public void focusLost(FocusEvent e) {
                if (tfMarca.getText().isEmpty()) {
                    tfMarca.setText("Escriba su marca...");
                    tfMarca.setForeground(Color.GRAY);
                }
            }
        });

        // ---------- SISTEMA OPERATIVO ----------
        JLabel lbl3 = new JLabel("Sistema Operativo:");
        lbl3.setBounds(20, 100, 150, 25);
        lbl3.setFont(labelFont);
        add(lbl3);

        cbSO = new JComboBox<>(new String[]{"Windows", "macOS", "Linux"});
        cbSO.setEditable(true);
        cbSO.setBounds(160, 100, 200, 25);
        add(cbSO);

        // ---------- RAM ----------
        JLabel lbl4 = new JLabel("RAM:");
        lbl4.setBounds(20, 140, 120, 25);
        lbl4.setFont(labelFont);
        add(lbl4);

        txtRam = new JTextField();
        txtRam.setBounds(160, 140, 200, 25);
        add(txtRam);

        // ---------- FECHA MANTENIMIENTO ----------
        JLabel lbl5 = new JLabel("Fecha Mant.:");
        lbl5.setBounds(20, 180, 120, 25);
        lbl5.setFont(labelFont);
        add(lbl5);

        txtFechaMant = new JTextField();
        txtFechaMant.setBounds(160, 180, 200, 25);
        add(txtFechaMant);

        // ---------- TIPO DE EQUIPO ----------
        JLabel lbl6 = new JLabel("Tipo Equipo:");
        lbl6.setBounds(20, 220, 120, 25);
        lbl6.setFont(labelFont);
        add(lbl6);

        cbTipo = new JComboBox<>(new String[]{"PC", "Laptop", "All-in-One", "Workstation", "Servidor", "Mini PC", "Tablet", "2 en 1"});
        cbTipo.setEditable(true);
        cbTipo.setBounds(160, 220, 200, 25);
        add(cbTipo);

        // ---------- MODELO ----------
        JLabel lbl7 = new JLabel("Modelo:");
        lbl7.setBounds(20, 260, 120, 25);
        lbl7.setFont(labelFont);
        add(lbl7);

        cbModelo = new JComboBox<>(new String[]{
                "Computadora personal", "PC de escritorio", "Laptop", "Netbook", "Tablet",
                "Estación de trabajo", "Servidor", "Mainframe", "Supercomputadora",
                "Computadora usable"
        });
        cbModelo.setEditable(true);
        cbModelo.setBounds(160, 260, 200, 25);
        add(cbModelo);

        tfModelo = (JTextField) cbModelo.getEditor().getEditorComponent();
        tfModelo.setText("Escriba su modelo...");
        tfModelo.setForeground(Color.GRAY);
        tfModelo.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (tfModelo.getText().equals("Escriba su modelo...")) {
                    tfModelo.setText("");
                    tfModelo.setForeground(Color.BLACK);
                }
            }
            public void focusLost(FocusEvent e) {
                if (tfModelo.getText().isEmpty()) {
                    tfModelo.setText("Escriba su modelo...");
                    tfModelo.setForeground(Color.GRAY);
                }
            }
        });

        // ---------- ALMACENAMIENTO ----------
        JLabel lblAlm = new JLabel("Almacenamiento:");
        lblAlm.setBounds(20, 300, 120, 25);
        lblAlm.setFont(labelFont);
        add(lblAlm);

        txtAlmacenamiento = new JTextField();
        txtAlmacenamiento.setBounds(160, 300, 200, 25);
        add(txtAlmacenamiento);

        // ---------- ESTADO ----------
        JLabel lbl8 = new JLabel("Estado:");
        lbl8.setBounds(20, 340, 120, 25);
        lbl8.setFont(labelFont);
        add(lbl8);

        cbEstado = new JComboBox<>(new String[]{"Activo", "Inactivo", "No válido", "En línea", "No disponible"});
        cbEstado.setEditable(true);
        cbEstado.setBounds(160, 340, 200, 25);
        add(cbEstado);

        // ---------- FECHA REGISTRO ----------
        JLabel lbl9 = new JLabel("F. Registro:");
        lbl9.setBounds(20, 380, 120, 25);
        lbl9.setFont(labelFont);
        add(lbl9);

        txtRegistro = new JTextField();
        txtRegistro.setBounds(160, 380, 200, 25);
        add(txtRegistro);

        // ---------- BOTONES ----------
        JButton btnRegistrar = new JButton("💾 Registrar");
        btnRegistrar.setBounds(20, 420, 150, 35);
        btnRegistrar.setBackground(new Color(0, 150, 250));
        btnRegistrar.setForeground(Color.WHITE);
        btnRegistrar.addActionListener(this::registrarEquipo);
        add(btnRegistrar);

        JButton btnActualizar = new JButton("♻ Actualizar");
        btnActualizar.setBounds(180, 420, 150, 35);
        btnActualizar.setBackground(new Color(255, 160, 0));
        btnActualizar.setForeground(Color.WHITE);
        add(btnActualizar);

        JButton btnEliminar = new JButton("🗑 Eliminar");
        btnEliminar.setBounds(20, 460, 150, 35);
        btnEliminar.setBackground(new Color(230, 0, 0));
        btnEliminar.setForeground(Color.WHITE);
        add(btnEliminar);

        JButton btnLimpiar = new JButton("🧹 Limpiar");
        btnLimpiar.setBounds(180, 460, 150, 35);
        btnLimpiar.setBackground(new Color(100, 100, 100));
        btnLimpiar.setForeground(Color.WHITE);
        btnLimpiar.addActionListener(e -> limpiarCampos());
        add(btnLimpiar);

        JButton btnListar = new JButton("📋 Listar");
        btnListar.setBounds(100, 500, 150, 35);
        btnListar.setBackground(new Color(50, 200, 50));
        btnListar.setForeground(Color.WHITE);
        btnListar.addActionListener(e -> cargarTabla());
        add(btnListar);

        // ---------- TABLA ----------
        tablaEquipos = new JTable(new DefaultTableModel(
                new Object[]{"ID", "Código", "Marca", "SO", "RAM", "F. Mant.", "Tipo", "Modelo",
                        "Almacen.", "Estado", "F. Registro"}, 0));
        JScrollPane scroll = new JScrollPane(tablaEquipos);
        scroll.setBounds(380, 20, 700, 600);
        add(scroll);
    }

    private void registrarEquipo(ActionEvent evt) {
        String marca = tfMarca.getText().equals("Escriba su marca...") ? "" : tfMarca.getText();
        String modelo = tfModelo.getText().equals("Escriba su modelo...") ? "" : tfModelo.getText();

        Equipo e = new Equipo(
                0,
                txtCodigo.getText(),
                marca,
                (String) cbSO.getSelectedItem(),
                txtRam.getText(),
                txtFechaMant.getText(),
                (String) cbTipo.getSelectedItem(),
                modelo,
                txtAlmacenamiento.getText(),
                (String) cbEstado.getSelectedItem(),
                txtRegistro.getText()
        );

        if (controller.registrar(e)) {
            JOptionPane.showMessageDialog(this, "Equipo registrado ✔");
            cargarTabla();
        } else {
            JOptionPane.showMessageDialog(this, "Error al registrar ❌");
        }
    }

    public void cargarTabla() {
        List<Equipo> lista = controller.listar();
        DefaultTableModel modelo = (DefaultTableModel) tablaEquipos.getModel();
        modelo.setRowCount(0);

        for (Equipo e : lista) {
            modelo.addRow(new Object[]{
                    e.getId(), e.getCodigo(), e.getMarca(), e.getSistemaOperativo(),
                    e.getRam(), e.getFechaMantenimiento(), e.getTipoEquipo(),
                    e.getModelo(), e.getAlmacenamiento(), e.getEstado(), e.getFechaRegistro()
            });
        }
    }

    private void limpiarCampos() {
        txtCodigo.setText("");
        tfMarca.setText("Escriba su marca...");
        tfMarca.setForeground(Color.GRAY);

        cbSO.setSelectedIndex(-1);
        txtRam.setText("");
        txtFechaMant.setText("");
        cbTipo.setSelectedIndex(-1);

        tfModelo.setText("Escriba su modelo...");
        tfModelo.setForeground(Color.GRAY);

        txtAlmacenamiento.setText("");
        cbEstado.setSelectedIndex(-1);
        txtRegistro.setText("");
    }
}