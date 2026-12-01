package exameninterfaz;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Arrays;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.border.Border;

public class Ventana extends JFrame implements ActionListener {
    private final DefaultListModel<Persona> modeloLista = new DefaultListModel<>();
    private final JList<Persona> listaPersonas = new JList<>(modeloLista);

    private final JTextArea areaDetalles = new JTextArea();
    private final JTextArea areaHistorial = new JTextArea();
    private final JTextArea areaResumen = new JTextArea();

    private final TextUIAdapter adaptadorDetalles;
    private final TextUIAdapter adaptadorHistorial;
    private final TextUIAdapter adaptadorResumen;

    private final JButton btnBorrar = new JButton("BORRAR");
    private final JButton btnActualizar = new JButton("ACTUALIZAR");
    private final JButton btnAtras = new JButton("ATRAS");
    private final JButton btnSiguiente = new JButton("SIGUIENTE");
    private final JButton btnEliminar = new JButton("ELIMINAR");

    private int indiceActual = -1;

    public Ventana() {
        super("Gestión de Personas y Transacciones");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 680);
        setLocationRelativeTo(null);

        adaptadorDetalles = new TextUIAdapter(areaDetalles);
        adaptadorHistorial = new TextUIAdapter(areaHistorial);
        adaptadorResumen = new TextUIAdapter(areaResumen);

        cargarDatosIniciales();
        construirInterfaz();
        conectarEventos();

        if (!modeloLista.isEmpty()) {
            seleccionarIndice(0);
        } else {
            limpiarVista();
        }

        setVisible(true);
    }

   private void cargarDatosIniciales() {
        modeloLista.addElement(new Persona(
            "Persona 1",
            "V-28.450.112",
            "+58 412-5550101",
            "persona1@correo.com",
            "Maracaibo",
            Arrays.asList(
                "12/10/2026 | Compra en tienda | $45.00",
                "25/10/2026 | Pago con tarjeta | $120.50",
                "08/11/2026 | Pedido en línea | $32.00"
            )
        ));

        modeloLista.addElement(new Persona(
            "Persona 2",
            "V-29.812.304",
            "+58 414-5550102",
            "persona2@correo.com",
            "Maracaibo",
            Arrays.asList(
                "03/11/2026 | Compra presencial | $80.00",
                "19/11/2026 | Abono a cuenta | $50.00"
            )
        ));

        modeloLista.addElement(new Persona(
            "Persona 3",
            "V-30.194.775",
            "+58 424-5550103",
            "persona3@correo.com",
            "Caracas",
            Arrays.asList(
                "01/10/2026 | Compra en línea | $210.00",
                "14/10/2026 | Servicio adicional | $15.75",
                "29/10/2026 | Compra directa | $64.25",
                "22/11/2026 | Renuevo plan | $99.00"
            )
        ));
    }

    private Border crearBordeRecuadro(String titulo) {
        return BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Color.DARK_GRAY, 2),
            titulo,
            0,
            0,
            new Font("SansSerif", Font.BOLD, 12),
            Color.BLACK
        );
    }

    private void configurarAreaTexto(JTextArea area, String titulo) {
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setFont(new Font("Monospaced", Font.PLAIN, 13));
        area.setBackground(Color.WHITE);
        area.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
    }

    private void construirInterfaz() {
        JPanel raiz = new JPanel(new GridBagLayout());
        raiz.setBackground(new Color(235, 235, 235));
        raiz.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.fill = GridBagConstraints.BOTH;

       
        listaPersonas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        listaPersonas.setFont(new Font("SansSerif", Font.PLAIN, 14));
        JScrollPane scrollLista = new JScrollPane(listaPersonas);
        scrollLista.setBorder(crearBordeRecuadro("PERSONAS"));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridheight = 2;
        gbc.weightx = 0.20;
        gbc.weighty = 1.0;
        raiz.add(scrollLista, gbc);

        
        configurarAreaTexto(areaDetalles, "DETALLES:");
        JScrollPane scrollDetalles = new JScrollPane(areaDetalles);
        scrollDetalles.setBorder(crearBordeRecuadro("DETALLES:"));

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.gridheight = 1;
        gbc.weightx = 0.50;
        gbc.weighty = 0.62;
        raiz.add(scrollDetalles, gbc);

        
        configurarAreaTexto(areaHistorial, "HISTORIAL DE TRANSACCIONES:");
        JScrollPane scrollHistorial = new JScrollPane(areaHistorial);
        scrollHistorial.setBorder(crearBordeRecuadro("HISTORIAL DE TRANSACCIONES:"));

        gbc.gridx = 2;
        gbc.gridy = 0;
        gbc.gridheight = 2;
        gbc.weightx = 0.30;
        gbc.weighty = 1.0;
        raiz.add(scrollHistorial, gbc);

       
        JPanel panelInferiorCentro = new JPanel(new GridBagLayout());
        panelInferiorCentro.setOpaque(false);

        GridBagConstraints subGbc = new GridBagConstraints();
        subGbc.insets = new Insets(2, 2, 2, 2);
        subGbc.fill = GridBagConstraints.BOTH;

        
        JPanel panelBotones = new JPanel(new GridBagLayout());
        panelBotones.setOpaque(false);

        JPanel gridSuperior = new JPanel(new GridLayout(2, 2, 6, 6));
        gridSuperior.setOpaque(false);
        estilizarBoton(btnBorrar);
        estilizarBoton(btnActualizar);
        estilizarBoton(btnAtras);
        estilizarBoton(btnSiguiente);
        gridSuperior.add(btnBorrar);
        gridSuperior.add(btnActualizar);
        gridSuperior.add(btnAtras);
        gridSuperior.add(btnSiguiente);

        estilizarBoton(btnEliminar);

        GridBagConstraints bGbc = new GridBagConstraints();
        bGbc.gridx = 0;
        bGbc.gridy = 0;
        bGbc.weightx = 1.0;
        bGbc.weighty = 0.72;
        bGbc.fill = GridBagConstraints.BOTH;
        bGbc.insets = new Insets(0, 0, 6, 0);
        panelBotones.add(gridSuperior, bGbc);

        bGbc.gridy = 1;
        bGbc.weighty = 0.28;
        bGbc.insets = new Insets(0, 0, 0, 0);
        panelBotones.add(btnEliminar, bGbc);

        subGbc.gridx = 0;
        subGbc.gridy = 0;
        subGbc.weightx = 0.56;
        subGbc.weighty = 1.0;
        panelInferiorCentro.add(panelBotones, subGbc);

       
        configurarAreaTexto(areaResumen, "RESUMEN");
        JScrollPane scrollResumen = new JScrollPane(areaResumen);
        scrollResumen.setBorder(crearBordeRecuadro("RESUMEN"));

        subGbc.gridx = 1;
        subGbc.gridy = 0;
        subGbc.weightx = 0.44;
        subGbc.weighty = 1.0;
        panelInferiorCentro.add(scrollResumen, subGbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.gridheight = 1;
        gbc.weightx = 0.50;
        gbc.weighty = 0.38;
        raiz.add(panelInferiorCentro, gbc);

        setLayout(new BorderLayout());
        add(raiz, BorderLayout.CENTER);
    }

    private void estilizarBoton(JButton boton) {
        boton.setFont(new Font("SansSerif", Font.BOLD, 12));
        boton.setBackground(new Color(248, 248, 248));
        boton.setForeground(Color.BLACK);
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.DARK_GRAY, 2),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
    }

    private void conectarEventos() {
        btnBorrar.addActionListener(this);
        btnActualizar.addActionListener(this);
        btnAtras.addActionListener(this);
        btnSiguiente.addActionListener(this);
        btnEliminar.addActionListener(this);

        listaPersonas.addMouseListener(new Mouse(listaPersonas, () -> {
            int idx = listaPersonas.getSelectedIndex();
            if (idx != -1) {
                seleccionarIndice(idx);
            }
        }));

        listaPersonas.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int idx = listaPersonas.getSelectedIndex();
                if (idx != -1 && idx != indiceActual) {
                    seleccionarIndice(idx);
                }
            }
        });

        Teclas manejadorTeclas = new Teclas(this::mostrarAnterior, this::mostrarSiguiente);
        addKeyListener(manejadorTeclas);
        listaPersonas.addKeyListener(manejadorTeclas);
        setFocusable(true);
    }

    private void seleccionarIndice(int nuevoIndice) {
        if (modeloLista.isEmpty() || nuevoIndice < 0 || nuevoIndice >= modeloLista.size()) {
            limpiarVista();
            return;
        }
        indiceActual = nuevoIndice;
        listaPersonas.setSelectedIndex(indiceActual);
        listaPersonas.ensureIndexIsVisible(indiceActual);
        mostrarPersona(modeloLista.get(indiceActual));
        actualizarEstadoControles();
    }

    private void mostrarPersona(Persona persona) {
        adaptadorDetalles.setText(persona.toDetalles());
        adaptadorHistorial.setText(persona.toHistorialTexto());
        adaptadorResumen.setText(persona.toResumen());
    }

    private void limpiarVista() {
        indiceActual = -1;
        adaptadorDetalles.setText("No hay personas disponibles.");
        adaptadorHistorial.setText("Sin historial disponible.");
        adaptadorResumen.setText("Sin resumen disponible.");
        actualizarEstadoControles();
    }

    private void actualizarEstadoControles() {
        boolean hayPersonas = !modeloLista.isEmpty() && indiceActual >= 0;
        btnBorrar.setEnabled(hayPersonas);
        btnActualizar.setEnabled(hayPersonas);
        btnEliminar.setEnabled(!modeloLista.isEmpty());
        btnAtras.setEnabled(hayPersonas && indiceActual > 0);
        btnSiguiente.setEnabled(hayPersonas && indiceActual < modeloLista.size() - 1);
    }

    private void mostrarAnterior() {
        if (indiceActual > 0) {
            seleccionarIndice(indiceActual - 1);
        }
    }

    private void mostrarSiguiente() {
        if (indiceActual >= 0 && indiceActual < modeloLista.size() - 1) {
            seleccionarIndice(indiceActual + 1);
        }
    }

    private void borrarPersonaActual() {
        if (indiceActual < 0 || indiceActual >= modeloLista.size()) {
            return;
        }
        modeloLista.remove(indiceActual);
        if (modeloLista.isEmpty()) {
            limpiarVista();
        } else {
            int siguienteIndice = Math.min(indiceActual, modeloLista.size() - 1);
            seleccionarIndice(siguienteIndice);
        }
    }

    private void eliminarTodasLasPersonas() {
        if (modeloLista.isEmpty()) {
            return;
        }
        int confirmacion = JOptionPane.showConfirmDialog(
            this,
            "¿Seguro que deseas eliminar a todas las personas?",
            "Confirmar eliminación total",
            JOptionPane.YES_NO_OPTION
        );
        if (confirmacion == JOptionPane.YES_OPTION) {
            modeloLista.clear();
            limpiarVista();
        }
    }

    private void actualizarInformacionCliente() {
        if (indiceActual < 0 || indiceActual >= modeloLista.size()) {
            return;
        }
        Persona actual = modeloLista.get(indiceActual);

        JTextField campoNombre = new JTextField(actual.getNombre(), 22);
        JTextField campoDocumento = new JTextField(actual.getDocumento(), 22);
        JTextField campoTelefono = new JTextField(actual.getTelefono(), 22);
        JTextField campoCorreo = new JTextField(actual.getCorreo(), 22);
        JTextField campoCiudad = new JTextField(actual.getCiudad(), 22);

        JTextArea areaEditarHistorial = new JTextArea(5, 28);
        areaEditarHistorial.setLineWrap(true);
        areaEditarHistorial.setWrapStyleWord(true);
        StringBuilder historialInicial = new StringBuilder();
        for (int i = 0; i < actual.getTransacciones().size(); i++) {
            historialInicial.append(actual.getTransacciones().get(i));
            if (i < actual.getTransacciones().size() - 1) {
                historialInicial.append("\n");
            }
        }
        areaEditarHistorial.setText(historialInicial.toString());

        JPanel panelCampos = new JPanel(new GridLayout(0, 2, 8, 8));
        panelCampos.add(new JLabel("Nombre:"));
        panelCampos.add(campoNombre);
        panelCampos.add(new JLabel("Documento:"));
        panelCampos.add(campoDocumento);
        panelCampos.add(new JLabel("Teléfono:"));
        panelCampos.add(campoTelefono);
        panelCampos.add(new JLabel("Correo:"));
        panelCampos.add(campoCorreo);
        panelCampos.add(new JLabel("Ciudad:"));
        panelCampos.add(campoCiudad);

        JPanel formulario = new JPanel(new BorderLayout(0, 10));
        formulario.add(panelCampos, BorderLayout.NORTH);

        JPanel panelHistorial = new JPanel(new BorderLayout(0, 4));
        panelHistorial.add(new JLabel("Historial de transacciones (una por línea):"), BorderLayout.NORTH);
        panelHistorial.add(new JScrollPane(areaEditarHistorial), BorderLayout.CENTER);
        formulario.add(panelHistorial, BorderLayout.CENTER);

        int resultado = JOptionPane.showConfirmDialog(
            this,
            formulario,
            "Actualizar datos del cliente y transacciones",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );

        if (resultado == JOptionPane.OK_OPTION) {
            String nuevoNombre = campoNombre.getText().trim();
            if (!nuevoNombre.isEmpty()) {
                actual.setNombre(nuevoNombre);
            }
            actual.setDocumento(campoDocumento.getText().trim());
            actual.setTelefono(campoTelefono.getText().trim());
            actual.setCorreo(campoCorreo.getText().trim());
            actual.setCiudad(campoCiudad.getText().trim());

            List<String> nuevasTransacciones = new java.util.ArrayList<>();
            for (String linea : areaEditarHistorial.getText().split("\\R")) {
                String limpia = linea.trim();
                if (!limpia.isEmpty()) {
                    nuevasTransacciones.add(limpia);
                }
            }
            actual.getTransacciones().clear();
            actual.getTransacciones().addAll(nuevasTransacciones);

            modeloLista.set(indiceActual, actual);
            seleccionarIndice(indiceActual);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object origen = e.getSource();
        if (origen == btnBorrar) {
            borrarPersonaActual();
        } else if (origen == btnActualizar) {
            actualizarInformacionCliente();
        } else if (origen == btnAtras) {
            mostrarAnterior();
        } else if (origen == btnSiguiente) {
            mostrarSiguiente();
        } else if (origen == btnEliminar) {
            eliminarTodasLasPersonas();
        }
    }
}