/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.ajedrez;

import com.formdev.flatlaf.themes.FlatMacDarkLaf;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import static javax.swing.SwingConstants.CENTER;
import javax.swing.UIManager;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author X4VIER19
 */
public class tablero extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(tablero.class.getName());

    private static final String FONT_NAME = "Segoe UI Symbol";
    private static final int FONT_SIZE = 24;
    private static final int CELL_SIZE = 80;
    private static final Color COLOR_CASILLA_BLANCA = new Color(240, 217, 181);
    private static final Color COLOR_CASILLA_NEGRA = new Color(181, 136, 99);

    // Símbolos de piezas NEGRAS
    private static final String TORRE_NEGRA = "♜";
    private static final String CABALLO_NEGRO = "♞";
    private static final String ALFIL_NEGRO = "♝";
    private static final String REINA_NEGRA = "♛";
    private static final String REY_NEGRO = "♚";
    private static final String PEON_NEGRO = "♟";

    // Símbolos de piezas BLANCAS
    private static final String TORRE_BLANCA = "♖";
    private static final String CABALLO_BLANCO = "♘";
    private static final String ALFIL_BLANCO = "♗";
    private static final String REINA_BLANCA = "♕";
    private static final String REY_BLANCO = "♔";
    private static final String PEON_BLANCO = "♙";

    private AnalizarPartida analizador;
    private List<EstadoTablero> historialEstados;
    private List<String> movimientos;
    private int movimientoActual;

    private javax.swing.Timer timerReproduccion;
    private boolean estaReproduciendo;

    /**
     * Creates new form tablero
     */
    public tablero() {
        initComponents();
        configurarTableroAjedrez();
        colocarPiezasIniciales();

        analizador = new AnalizarPartida();
        movimientos = new ArrayList<>();
        movimientoActual = 0;
        historialEstados = new ArrayList<>();
        guardarEstadoActual();
        estaReproduciendo = false;

        inicializarTimer();
        configurarBotones();
        actualizarIndicadorMovimiento();

        setLocationRelativeTo(null);
        ajustarImagen(labelLogoAjedrez, "/imagenes/Ajedrez_logo.png");
    }

    private void configurarTableroAjedrez() {
        tableTablero.setRowHeight(CELL_SIZE);
        tableTablero.setFont(new Font(FONT_NAME, Font.PLAIN, FONT_SIZE));
        tableTablero.setRowSelectionAllowed(false);
        tableTablero.setColumnSelectionAllowed(false);
        tableTablero.setCellSelectionEnabled(false);
        tableTablero.getTableHeader().setPreferredSize(new java.awt.Dimension(0, 35));
        tableTablero.getTableHeader().setReorderingAllowed(false);

        // Centrar el contenido de las celdas y alternar colores
        tableTablero.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {

                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

                // Alternar colores de casillas
                if ((row + column) % 2 == 0) {
                    c.setBackground(COLOR_CASILLA_BLANCA);
                } else {
                    c.setBackground(COLOR_CASILLA_NEGRA);
                }

                setHorizontalAlignment(CENTER);
                setVerticalAlignment(CENTER);
                setFont(new Font(FONT_NAME, Font.PLAIN, FONT_SIZE));

                return c;
            }
        });

        for (int i = 0; i < tableTablero.getColumnCount(); i++) {
            tableTablero.getColumnModel().getColumn(i).setPreferredWidth(CELL_SIZE);
            tableTablero.getColumnModel().getColumn(i).setMaxWidth(CELL_SIZE);
            tableTablero.getColumnModel().getColumn(i).setMinWidth(CELL_SIZE);
        }

        // Configurar modelo de datos
        tableTablero.setModel(new DefaultTableModel(
                new Object[][]{
                    {"", "", "", "", "", "", "", ""},
                    {"", "", "", "", "", "", "", ""},
                    {"", "", "", "", "", "", "", ""},
                    {"", "", "", "", "", "", "", ""},
                    {"", "", "", "", "", "", "", ""},
                    {"", "", "", "", "", "", "", ""},
                    {"", "", "", "", "", "", "", ""},
                    {"", "", "", "", "", "", "", ""}
                },
                new String[]{
                    "A", "B", "C", "D", "E", "F", "G", "H"
                }
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        });

        tableTablero.setRowHeight(CELL_SIZE);
        tableTablero.setTableHeader(null);

        // **AGREGAR ESTAS LÍNEAS**
        // Calcular tamaño exacto del tablero: 8 columnas x 80px + bordes
        int anchoTablero = CELL_SIZE * 8 + 2;
        int altoTablero = CELL_SIZE * 8 + 2;

        tableTablero.setPreferredScrollableViewportSize(new Dimension(anchoTablero, altoTablero));
        scrollTablero.setPreferredSize(new Dimension(anchoTablero + 20, altoTablero + 20));

        // Desactivar las barras de desplazamiento
        scrollTablero.setHorizontalScrollBarPolicy(javax.swing.JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollTablero.setVerticalScrollBarPolicy(javax.swing.JScrollPane.VERTICAL_SCROLLBAR_NEVER);
    }

    private void colocarPiezasIniciales() {
        DefaultTableModel model = (DefaultTableModel) tableTablero.getModel();

        // Piezas negras (fila 0)
        model.setValueAt(TORRE_NEGRA, 0, 0);
        model.setValueAt(CABALLO_NEGRO, 0, 1);
        model.setValueAt(ALFIL_NEGRO, 0, 2);
        model.setValueAt(REINA_NEGRA, 0, 3);
        model.setValueAt(REY_NEGRO, 0, 4);
        model.setValueAt(ALFIL_NEGRO, 0, 5);
        model.setValueAt(CABALLO_NEGRO, 0, 6);
        model.setValueAt(TORRE_NEGRA, 0, 7);

        // Peones negros (fila 1)
        for (int i = 0; i < 8; i++) {
            model.setValueAt(PEON_NEGRO, 1, i);
        }

        // Peones blancos (fila 6)
        for (int i = 0; i < 8; i++) {
            model.setValueAt(PEON_BLANCO, 6, i);
        }

        // Piezas blancas (fila 7)
        model.setValueAt(TORRE_BLANCA, 7, 0);
        model.setValueAt(CABALLO_BLANCO, 7, 1);
        model.setValueAt(ALFIL_BLANCO, 7, 2);
        model.setValueAt(REINA_BLANCA, 7, 3);
        model.setValueAt(REY_BLANCO, 7, 4);
        model.setValueAt(ALFIL_BLANCO, 7, 5);
        model.setValueAt(CABALLO_BLANCO, 7, 6);
        model.setValueAt(TORRE_BLANCA, 7, 7);
    }

    private void limpiarTablero() {
        DefaultTableModel model = (DefaultTableModel) tableTablero.getModel();
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                model.setValueAt("", row, col);
            }
        }
    }

    private void inicializarTimer() {
        timerReproduccion = new javax.swing.Timer(1000, new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                if (movimientoActual < movimientos.size()) {
                    String movimiento = movimientos.get(movimientoActual);
                    ejecutarMovimiento(movimiento);
                    movimientoActual++;
                    guardarEstadoActual();
                    actualizarIndicadorMovimiento();
                } else {
                    detenerReproduccion();
                    JOptionPane.showMessageDialog(tablero.this, "Reproducción finalizada");
                }
            }
        });
    }

    private void configurarBotones() {
        // Configurar eventos de los botones
        btnCargar.addActionListener(evt -> cargarPartida());
        btnInfo.addActionListener(evt -> mostrarInformacion());
        btnCerrar.addActionListener(evt -> System.exit(0));

        btnInicio.addActionListener(evt -> irAlInicio());
        btnAtras.addActionListener(evt -> retrocederMovimiento());
        btnPlayPausa.addActionListener(evt -> toggleReproduccion());
        btnSiguiente.addActionListener(evt -> avanzarMovimiento());
        btnFinal.addActionListener(evt -> irAlFinal());
        btnReiniciar.addActionListener(evt -> reiniciarPartida());

        // Estado inicial de botones
        btnPlayPausa.setBackground(new Color(102, 102, 102));
    }

    private void cargarPartida() {
        if (estaReproduciendo) {
            detenerReproduccion();
        }

        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Selecciona un archivo de texto");
        fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
        fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Archivos de texto", "txt"));

        int seleccion = fileChooser.showOpenDialog(this);

        if (seleccion == JFileChooser.APPROVE_OPTION) {
            File archivo = fileChooser.getSelectedFile();
            try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
                String linea;
                StringBuilder contenido = new StringBuilder();
                while ((linea = br.readLine()) != null) {
                    contenido.append(linea).append("\n");
                }
                jTextArea1.setText(contenido.toString());

                analizador.parsearPartida(contenido.toString());
                movimientos = analizador.getMovimientos();
                movimientoActual = 0;

                limpiarTablero();
                colocarPiezasIniciales();

                historialEstados.clear();
                guardarEstadoActual();

                btnPlayPausa.setEnabled(true);

                actualizarIndicadorMovimiento();
                JOptionPane.showMessageDialog(this,
                        "Partida cargada: " + analizador.getCantidadMovimientos()
                        + " movimientos encontrados");

            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this,
                        "Error al leer el archivo: " + ex.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void mostrarInformacion() {
        String info = "AJEDREZ - Reproductor de Partidas\n\n"
                + "Instrucciones:\n"
                + "1. Cargar Partida: Carga un archivo .txt con la notación de la partida\n"
                + "2. Reproducir: Reproduce la partida automáticamente\n"
                + "3. Navegación: Usa los botones para moverte entre jugadas\n\n"
                + "Movimientos cargados: " + movimientos.size() + "\n"
                + "Movimiento actual: " + movimientoActual;

        JOptionPane.showMessageDialog(this, info, "Información", JOptionPane.INFORMATION_MESSAGE);
    }

    private void irAlInicio() {
        if (estaReproduciendo) {
            detenerReproduccion();
        }

        if (!historialEstados.isEmpty()) {
            movimientoActual = 0;
            DefaultTableModel model = (DefaultTableModel) tableTablero.getModel();
            historialEstados.get(0).restaurar(model);
            actualizarIndicadorMovimiento();
        }
    }

    private void retrocederMovimiento() {
        if (movimientoActual > 0) {
            movimientoActual--;
            if (movimientoActual < historialEstados.size()) {
                DefaultTableModel model = (DefaultTableModel) tableTablero.getModel();
                historialEstados.get(movimientoActual).restaurar(model);
                actualizarIndicadorMovimiento();
            }
        } else {
            JOptionPane.showMessageDialog(this, "Ya estás en el inicio de la partida");
        }
    }

    private void toggleReproduccion() {
        if (estaReproduciendo) {
            detenerReproduccion();
        } else {
            iniciarReproduccion();
        }
    }

    private void avanzarMovimiento() {
        if (movimientoActual < movimientos.size()) {
            String movimiento = movimientos.get(movimientoActual);
            ejecutarMovimiento(movimiento);
            movimientoActual++;
            guardarEstadoActual();
            actualizarIndicadorMovimiento();
        } else {
            JOptionPane.showMessageDialog(this, "No hay más movimientos");
        }
    }

    private void irAlFinal() {
        if (movimientos.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay ninguna partida cargada");
            return;
        }

        if (estaReproduciendo) {
            detenerReproduccion();
        }

        if (movimientoActual >= movimientos.size()) {
            JOptionPane.showMessageDialog(this, "Ya estás en el último movimiento");
            return;
        }

        while (movimientoActual < movimientos.size()) {
            String movimiento = movimientos.get(movimientoActual);
            ejecutarMovimiento(movimiento);
            movimientoActual++;
            guardarEstadoActual();
        }

        actualizarIndicadorMovimiento();
        JOptionPane.showMessageDialog(this, "Partida finalizada");
    }

    private void reiniciarPartida() {
        if (estaReproduciendo) {
            detenerReproduccion();
        }

        if (movimientos.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay ninguna partida cargada");
            return;
        }

        movimientoActual = 0;

        if (!historialEstados.isEmpty()) {
            DefaultTableModel model = (DefaultTableModel) tableTablero.getModel();
            historialEstados.get(0).restaurar(model);

            EstadoTablero estadoInicial = historialEstados.get(0);
            historialEstados.clear();
            historialEstados.add(estadoInicial);

            actualizarIndicadorMovimiento();
            JOptionPane.showMessageDialog(this, "Partida reiniciada");
        }
    }

    private void iniciarReproduccion() {
        if (movimientos.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay ninguna partida cargada");
            return;
        }

        if (movimientoActual >= movimientos.size()) {
            JOptionPane.showMessageDialog(this,
                    "La partida ya terminó. Reinicia para reproducir nuevamente.");
            return;
        }

        estaReproduciendo = true;
        timerReproduccion.start();

        btnPlayPausa.setText("⏸ Pausar");
        btnPlayPausa.setBackground(new Color(231, 76, 60));
        btnCargar.setEnabled(false);
        btnReiniciar.setEnabled(false);
        btnSiguiente.setEnabled(false);
        btnAtras.setEnabled(false);
        btnInicio.setEnabled(false);
        btnFinal.setEnabled(false);
    }

    private void detenerReproduccion() {
        estaReproduciendo = false;
        timerReproduccion.stop();

        btnPlayPausa.setText("▶ Reproducir");
        btnPlayPausa.setBackground(new Color(0, 153, 51));
        btnCargar.setEnabled(true);
        btnReiniciar.setEnabled(true);
        btnSiguiente.setEnabled(true);
        btnAtras.setEnabled(true);
        btnInicio.setEnabled(true);
        btnFinal.setEnabled(true);
    }

    private String obtenerSimboloPieza(char tipoPieza, boolean esBlanca) {
        switch (tipoPieza) {
            case 'P':
                return esBlanca ? PEON_BLANCO : PEON_NEGRO;
            case 'N':
                return esBlanca ? CABALLO_BLANCO : CABALLO_NEGRO;
            case 'B':
                return esBlanca ? ALFIL_BLANCO : ALFIL_NEGRO;
            case 'R':
                return esBlanca ? TORRE_BLANCA : TORRE_NEGRA;
            case 'Q':
                return esBlanca ? REINA_BLANCA : REINA_NEGRA;
            case 'K':
                return esBlanca ? REY_BLANCO : REY_NEGRO;
            default:
                return "";
        }
    }

    private void ejecutarMovimiento(String movimiento) {
        DefaultTableModel model = (DefaultTableModel) tableTablero.getModel();
        AnalizarPartida.InfoMovimiento info = analizador.analizarMovimiento(movimiento, movimientoActual);

        if (info.esEnroqueCorto) {
            ejecutarEnroqueCorto(model, info.esBlanca);
            return;
        }

        if (info.esEnroqueLargo) {
            ejecutarEnroqueLargo(model, info.esBlanca);
            return;
        }

        if (info.coordDestino == null) {
            JOptionPane.showMessageDialog(this,
                    "Error: No se pudo analizar el movimiento '" + movimiento + "'");
            return;
        }

        String pieza = obtenerSimboloPieza(info.tipoPieza, info.esBlanca);
        boolean exito = buscarYMoverPieza(model, pieza, info);

        if (!exito) {
            JOptionPane.showMessageDialog(this,
                    "Error: No se pudo ejecutar el movimiento " + movimiento);
        }
    }

    private void ejecutarEnroqueCorto(DefaultTableModel model, boolean esBlanca) {
        if (esBlanca) {
            model.setValueAt("", 7, 4);
            model.setValueAt("", 7, 7);
            model.setValueAt(REY_BLANCO, 7, 6);
            model.setValueAt(TORRE_BLANCA, 7, 5);
        } else {
            model.setValueAt("", 0, 4);
            model.setValueAt("", 0, 7);
            model.setValueAt(REY_NEGRO, 0, 6);
            model.setValueAt(TORRE_NEGRA, 0, 5);
        }
    }

    private void ejecutarEnroqueLargo(DefaultTableModel model, boolean esBlanca) {
        if (esBlanca) {
            model.setValueAt("", 7, 4);
            model.setValueAt("", 7, 0);
            model.setValueAt(REY_BLANCO, 7, 2);
            model.setValueAt(TORRE_BLANCA, 7, 3);
        } else {
            model.setValueAt("", 0, 4);
            model.setValueAt("", 0, 0);
            model.setValueAt(REY_NEGRO, 0, 2);
            model.setValueAt(TORRE_NEGRA, 0, 3);
        }
    }

    private boolean buscarYMoverPieza(DefaultTableModel model, String pieza, AnalizarPartida.InfoMovimiento info) {
        int rowDestino = info.coordDestino[0];
        int colDestino = info.coordDestino[1];

        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Object valorCelda = model.getValueAt(row, col);

                if (valorCelda != null && valorCelda.equals(pieza)) {
                    if (info.columnaOrigen != null && col != (info.columnaOrigen - 'a')) {
                        continue;
                    }
                    if (info.filaOrigen != null && row != (8 - Character.getNumericValue(info.filaOrigen))) {
                        continue;
                    }
                    if (esMovimientoValido(row, col, rowDestino, colDestino, pieza)) {
                        model.setValueAt("", row, col);
                        model.setValueAt(pieza, rowDestino, colDestino);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private boolean esMovimientoValido(int rowOrigen, int colOrigen, int rowDestino, int colDestino, String pieza) {
        DefaultTableModel model = (DefaultTableModel) tableTablero.getModel();
        Object piezaDestino = model.getValueAt(rowDestino, colDestino);
        boolean hayPiezaEnDestino = piezaDestino != null && !piezaDestino.toString().isEmpty();

        if (pieza.equals(PEON_BLANCO)) {
            return validarMovimientoPeonBlanco(rowOrigen, colOrigen, rowDestino, colDestino, hayPiezaEnDestino, piezaDestino);
        } else if (pieza.equals(PEON_NEGRO)) {
            return validarMovimientoPeonNegro(rowOrigen, colOrigen, rowDestino, colDestino, hayPiezaEnDestino, piezaDestino);
        } else if (pieza.equals(CABALLO_BLANCO) || pieza.equals(CABALLO_NEGRO)) {
            return validarMovimientoCaballo(rowOrigen, colOrigen, rowDestino, colDestino, hayPiezaEnDestino, piezaDestino, pieza);
        } else if (pieza.equals(ALFIL_BLANCO) || pieza.equals(ALFIL_NEGRO)) {
            return validarMovimientoAlfil(rowOrigen, colOrigen, rowDestino, colDestino, hayPiezaEnDestino, piezaDestino, pieza);
        } else if (pieza.equals(TORRE_BLANCA) || pieza.equals(TORRE_NEGRA)) {
            return validarMovimientoTorre(rowOrigen, colOrigen, rowDestino, colDestino, hayPiezaEnDestino, piezaDestino, pieza);
        }

        return true;
    }

    private boolean validarMovimientoAlfil(int rowOrigen, int colOrigen, int rowDestino, int colDestino,
            boolean hayPiezaEnDestino, Object piezaDestino, String pieza) {
        DefaultTableModel model = (DefaultTableModel) tableTablero.getModel();
        int difRow = Math.abs(rowDestino - rowOrigen);
        int difCol = Math.abs(colDestino - colOrigen);

        if (difRow != difCol) {
            return false;
        }

        int dirRow = (rowDestino > rowOrigen) ? 1 : -1;
        int dirCol = (colDestino > colOrigen) ? 1 : -1;
        int row = rowOrigen + dirRow;
        int col = colOrigen + dirCol;

        while (row != rowDestino && col != colDestino) {
            Object piezaEnCamino = model.getValueAt(row, col);
            if (piezaEnCamino != null && !piezaEnCamino.toString().isEmpty()) {
                return false;
            }
            row += dirRow;
            col += dirCol;
        }

        if (hayPiezaEnDestino) {
            String simboloDestino = piezaDestino.toString();
            if (pieza.equals(ALFIL_BLANCO)) {
                boolean esPiezaBlanca = simboloDestino.equals(PEON_BLANCO)
                        || simboloDestino.equals(TORRE_BLANCA)
                        || simboloDestino.equals(CABALLO_BLANCO)
                        || simboloDestino.equals(ALFIL_BLANCO)
                        || simboloDestino.equals(REINA_BLANCA)
                        || simboloDestino.equals(REY_BLANCO);
                return !esPiezaBlanca;
            } else {
                boolean esPiezaNegra = simboloDestino.equals(PEON_NEGRO)
                        || simboloDestino.equals(TORRE_NEGRA)
                        || simboloDestino.equals(CABALLO_NEGRO)
                        || simboloDestino.equals(ALFIL_NEGRO)
                        || simboloDestino.equals(REINA_NEGRA)
                        || simboloDestino.equals(REY_NEGRO);
                return !esPiezaNegra;
            }
        }

        return true;
    }

    private boolean validarMovimientoPeonBlanco(int rowOrigen, int colOrigen, int rowDestino, int colDestino, boolean hayPiezaEnDestino, Object piezaDestino) {
        DefaultTableModel model = (DefaultTableModel) tableTablero.getModel();
        int avance = rowOrigen - rowDestino;
        boolean mismaColumna = colOrigen == colDestino;
        boolean capturaEnDiagonal = Math.abs(colOrigen - colDestino) == 1 && avance == 1;

        if (avance == 1 && mismaColumna && !hayPiezaEnDestino) {
            return true;
        }

        if (avance == 2 && mismaColumna && rowOrigen == 6 && !hayPiezaEnDestino) {
            Object piezaIntermedia = model.getValueAt(rowOrigen - 1, colOrigen);
            return piezaIntermedia == null || piezaIntermedia.toString().isEmpty();
        }

        if (capturaEnDiagonal && hayPiezaEnDestino) {
            String simboloDestino = piezaDestino.toString();
            return simboloDestino.equals(PEON_NEGRO) || simboloDestino.equals(TORRE_NEGRA)
                    || simboloDestino.equals(CABALLO_NEGRO) || simboloDestino.equals(ALFIL_NEGRO)
                    || simboloDestino.equals(REINA_NEGRA) || simboloDestino.equals(REY_NEGRO);
        }

        return false;
    }

    private boolean validarMovimientoPeonNegro(int rowOrigen, int colOrigen, int rowDestino, int colDestino,
            boolean hayPiezaEnDestino, Object piezaDestino) {
        DefaultTableModel model = (DefaultTableModel) tableTablero.getModel();
        int avance = rowDestino - rowOrigen;
        boolean mismaColumna = colOrigen == colDestino;
        boolean capturaEnDiagonal = Math.abs(colOrigen - colDestino) == 1 && avance == 1;

        if (avance == 1 && mismaColumna && !hayPiezaEnDestino) {
            return true;
        }

        if (avance == 2 && mismaColumna && rowOrigen == 1 && !hayPiezaEnDestino) {
            Object piezaIntermedia = model.getValueAt(rowOrigen + 1, colOrigen);
            return piezaIntermedia == null || piezaIntermedia.toString().isEmpty();
        }

        if (capturaEnDiagonal && hayPiezaEnDestino) {
            String simboloDestino = piezaDestino.toString();
            return simboloDestino.equals(PEON_BLANCO) || simboloDestino.equals(TORRE_BLANCA)
                    || simboloDestino.equals(CABALLO_BLANCO) || simboloDestino.equals(ALFIL_BLANCO)
                    || simboloDestino.equals(REINA_BLANCA) || simboloDestino.equals(REY_BLANCO);
        }

        return false;
    }

    private boolean validarMovimientoCaballo(int rowOrigen, int colOrigen, int rowDestino, int colDestino,
            boolean hayPiezaEnDestino, Object piezaDestino, String pieza) {
        int difRow = Math.abs(rowDestino - rowOrigen);
        int difCol = Math.abs(colDestino - colOrigen);
        boolean esMovimientoL = (difRow == 2 && difCol == 1) || (difRow == 1 && difCol == 2);

        if (!esMovimientoL) {
            return false;
        }

        if (hayPiezaEnDestino) {
            String simboloDestino = piezaDestino.toString();
            if (pieza.equals(CABALLO_BLANCO)) {
                boolean esPiezaBlanca = simboloDestino.equals(PEON_BLANCO) || simboloDestino.equals(TORRE_BLANCA)
                        || simboloDestino.equals(CABALLO_BLANCO) || simboloDestino.equals(ALFIL_BLANCO)
                        || simboloDestino.equals(REINA_BLANCA) || simboloDestino.equals(REY_BLANCO);
                return !esPiezaBlanca;
            } else {
                boolean esPiezaNegra = simboloDestino.equals(PEON_NEGRO) || simboloDestino.equals(TORRE_NEGRA)
                        || simboloDestino.equals(CABALLO_NEGRO) || simboloDestino.equals(ALFIL_NEGRO)
                        || simboloDestino.equals(REINA_NEGRA) || simboloDestino.equals(REY_NEGRO);
                return !esPiezaNegra;
            }
        }

        return true;
    }

    private boolean validarMovimientoTorre(int rowOrigen, int colOrigen, int rowDestino, int colDestino,
            boolean hayPiezaEnDestino, Object piezaDestino, String pieza) {
        DefaultTableModel model = (DefaultTableModel) tableTablero.getModel();
        boolean mismaFila = rowOrigen == rowDestino;
        boolean mismaColumna = colOrigen == colDestino;

        if (!mismaFila && !mismaColumna) {
            return false;
        }

        if (mismaFila) {
            int dirCol = (colDestino > colOrigen) ? 1 : -1;
            int col = colOrigen + dirCol;
            while (col != colDestino) {
                Object piezaEnCamino = model.getValueAt(rowOrigen, col);
                if (piezaEnCamino != null && !piezaEnCamino.toString().isEmpty()) {
                    return false;
                }
                col += dirCol;
            }
        } else {
            int dirRow = (rowDestino > rowOrigen) ? 1 : -1;
            int row = rowOrigen + dirRow;
            while (row != rowDestino) {
                Object piezaEnCamino = model.getValueAt(row, colOrigen);
                if (piezaEnCamino != null && !piezaEnCamino.toString().isEmpty()) {
                    return false;
                }
                row += dirRow;
            }
        }

        if (hayPiezaEnDestino) {
            String simboloDestino = piezaDestino.toString();
            if (pieza.equals(TORRE_BLANCA)) {
                boolean esPiezaBlanca = simboloDestino.equals(PEON_BLANCO) || simboloDestino.equals(TORRE_BLANCA)
                        || simboloDestino.equals(CABALLO_BLANCO) || simboloDestino.equals(ALFIL_BLANCO)
                        || simboloDestino.equals(REINA_BLANCA) || simboloDestino.equals(REY_BLANCO);
                return !esPiezaBlanca;
            } else {
                boolean esPiezaNegra = simboloDestino.equals(PEON_NEGRO) || simboloDestino.equals(TORRE_NEGRA)
                        || simboloDestino.equals(CABALLO_NEGRO) || simboloDestino.equals(ALFIL_NEGRO)
                        || simboloDestino.equals(REINA_NEGRA) || simboloDestino.equals(REY_NEGRO);
                return !esPiezaNegra;
            }
        }

        return true;
    }

    private void guardarEstadoActual() {
        DefaultTableModel model = (DefaultTableModel) tableTablero.getModel();
        EstadoTablero estadoActual = new EstadoTablero(model);
        historialEstados.add(estadoActual);
    }

    private void actualizarIndicadorMovimiento() {
        String info = movimientoActual + "/" + movimientos.size();
        labelNumeroMovimiento.setText(info);

        if (movimientoActual > 0 && movimientoActual <= movimientos.size()) {
            String movimientoActualTexto = movimientos.get(movimientoActual - 1);
            int numeroJugada = (movimientoActual + 1) / 2;
            boolean esBlancas = (movimientoActual - 1) % 2 == 0;

            if (esBlancas) {
                labelTurno.setText("♔ Blancas");
                labelTurno.setForeground(Color.WHITE);
            } else {
                labelTurno.setText("♚ Negras");
                labelTurno.setForeground(Color.BLACK);
            }
        } else {
            labelTurno.setText("Inicio");
            labelTurno.setForeground(Color.WHITE);
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelTitulo = new javax.swing.JPanel();
        labelTitulo = new javax.swing.JLabel();
        btnCerrar = new javax.swing.JButton();
        labelLogoAjedrez = new javax.swing.JLabel();
        btnCreditos = new javax.swing.JButton();
        panelControl = new javax.swing.JPanel();
        toolbarGestion = new javax.swing.JToolBar();
        btnCargar = new javax.swing.JButton();
        btnInfo = new javax.swing.JButton();
        filler11 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 0), new java.awt.Dimension(0, 0), new java.awt.Dimension(32767, 0));
        panelInfo = new javax.swing.JPanel();
        filler3 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 0), new java.awt.Dimension(0, 0), new java.awt.Dimension(32767, 0));
        labelMovTexto = new javax.swing.JLabel();
        filler7 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 0), new java.awt.Dimension(0, 0), new java.awt.Dimension(32767, 0));
        labelNumeroMovimiento = new javax.swing.JLabel();
        filler6 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 0), new java.awt.Dimension(0, 0), new java.awt.Dimension(32767, 0));
        labelSeparador = new javax.swing.JLabel();
        filler5 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 0), new java.awt.Dimension(0, 0), new java.awt.Dimension(32767, 0));
        labelTurnoTexto = new javax.swing.JLabel();
        filler8 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 0), new java.awt.Dimension(0, 0), new java.awt.Dimension(32767, 0));
        labelTurno = new javax.swing.JLabel();
        filler4 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 0), new java.awt.Dimension(0, 0), new java.awt.Dimension(32767, 0));
        toolbarNavegacion = new javax.swing.JToolBar();
        filler1 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 0), new java.awt.Dimension(0, 0), new java.awt.Dimension(32767, 0));
        filler10 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 0), new java.awt.Dimension(0, 0), new java.awt.Dimension(32767, 0));
        btnInicio = new javax.swing.JButton();
        btnAtras = new javax.swing.JButton();
        btnPlayPausa = new javax.swing.JButton();
        btnReiniciar = new javax.swing.JButton();
        btnSiguiente = new javax.swing.JButton();
        btnFinal = new javax.swing.JButton();
        filler9 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 0), new java.awt.Dimension(0, 0), new java.awt.Dimension(32767, 0));
        filler2 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 0), new java.awt.Dimension(0, 0), new java.awt.Dimension(32767, 0));
        splitPaneCentral = new javax.swing.JSplitPane();
        panelTablero = new javax.swing.JPanel();
        labelTituloTablero = new javax.swing.JLabel();
        scrollTablero = new javax.swing.JScrollPane();
        tableTablero = new javax.swing.JTable();
        panelNotacion = new javax.swing.JPanel();
        labelTituloNotacion = new javax.swing.JLabel();
        scrollNotacion = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("CHESS READER");
        setIconImage(new javax.swing.ImageIcon(getClass().getResource("/imagenes/Ajedrez_nombre.png")).getImage());
        setResizable(false);

        panelTitulo.setBackground(new java.awt.Color(44, 62, 80));
        panelTitulo.setPreferredSize(new java.awt.Dimension(1280, 60));
        panelTitulo.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        labelTitulo.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        labelTitulo.setForeground(new java.awt.Color(255, 255, 255));
        labelTitulo.setText("AJEDREZ - Reproductor de Partidas");
        labelTitulo.setPreferredSize(new java.awt.Dimension(407, 60));
        panelTitulo.add(labelTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 0, 500, 60));

        btnCerrar.setBackground(new java.awt.Color(231, 76, 60));
        btnCerrar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnCerrar.setForeground(java.awt.Color.white);
        btnCerrar.setText("Cerrar");
        btnCerrar.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        panelTitulo.add(btnCerrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(1160, 10, 100, 40));

        labelLogoAjedrez.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/Ajedrez_logo.png"))); // NOI18N
        panelTitulo.add(labelLogoAjedrez, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 70, 60));

        btnCreditos.setBackground(new java.awt.Color(51, 153, 255));
        btnCreditos.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnCreditos.setForeground(java.awt.Color.white);
        btnCreditos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/copyright.png"))); // NOI18N
        btnCreditos.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btnCreditos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCreditosActionPerformed(evt);
            }
        });
        panelTitulo.add(btnCreditos, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 10, 40, 40));

        getContentPane().add(panelTitulo, java.awt.BorderLayout.PAGE_START);

        panelControl.setBackground(new java.awt.Color(52, 73, 94));
        panelControl.setPreferredSize(new java.awt.Dimension(1280, 60));
        panelControl.setLayout(new java.awt.BorderLayout());

        toolbarGestion.setBackground(new java.awt.Color(52, 73, 94));
        toolbarGestion.setFloatable(false);
        toolbarGestion.setRollover(true);

        btnCargar.setBackground(new java.awt.Color(52, 152, 219));
        btnCargar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnCargar.setForeground(java.awt.Color.white);
        btnCargar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/carpeta.png"))); // NOI18N
        btnCargar.setText("Cargar");
        btnCargar.setFocusable(false);
        btnCargar.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btnCargar.setMaximumSize(new java.awt.Dimension(108, 40));
        btnCargar.setPreferredSize(new java.awt.Dimension(100, 15));
        toolbarGestion.add(btnCargar);

        btnInfo.setBackground(new java.awt.Color(155, 89, 182));
        btnInfo.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnInfo.setForeground(java.awt.Color.white);
        btnInfo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/interrogacion.png"))); // NOI18N
        btnInfo.setText("Help");
        btnInfo.setFocusable(false);
        btnInfo.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btnInfo.setMaximumSize(new java.awt.Dimension(98, 40));
        btnInfo.setPreferredSize(new java.awt.Dimension(75, 15));
        btnInfo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInfoActionPerformed(evt);
            }
        });
        toolbarGestion.add(btnInfo);
        toolbarGestion.add(filler11);

        panelControl.add(toolbarGestion, java.awt.BorderLayout.LINE_START);

        panelInfo.setBackground(new java.awt.Color(52, 73, 94));
        panelInfo.setPreferredSize(new java.awt.Dimension(450, 60));
        panelInfo.setLayout(new javax.swing.BoxLayout(panelInfo, javax.swing.BoxLayout.LINE_AXIS));
        panelInfo.add(filler3);

        labelMovTexto.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        labelMovTexto.setForeground(new java.awt.Color(255, 255, 255));
        labelMovTexto.setText("Movimiento:");
        panelInfo.add(labelMovTexto);
        panelInfo.add(filler7);

        labelNumeroMovimiento.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        labelNumeroMovimiento.setForeground(new java.awt.Color(255, 255, 255));
        labelNumeroMovimiento.setText("0/0");
        panelInfo.add(labelNumeroMovimiento);
        panelInfo.add(filler6);

        labelSeparador.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        labelSeparador.setForeground(new java.awt.Color(255, 255, 255));
        labelSeparador.setText("|");
        panelInfo.add(labelSeparador);
        panelInfo.add(filler5);

        labelTurnoTexto.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        labelTurnoTexto.setForeground(new java.awt.Color(255, 255, 255));
        labelTurnoTexto.setText("Turno: ");
        panelInfo.add(labelTurnoTexto);
        panelInfo.add(filler8);

        labelTurno.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        labelTurno.setForeground(new java.awt.Color(255, 255, 255));
        labelTurno.setText("Blancas");
        panelInfo.add(labelTurno);
        panelInfo.add(filler4);

        panelControl.add(panelInfo, java.awt.BorderLayout.LINE_END);
        panelInfo.getAccessibleContext().setAccessibleName("");

        toolbarNavegacion.setBackground(new java.awt.Color(52, 73, 94));
        toolbarNavegacion.setFloatable(false);
        toolbarNavegacion.setRollover(true);
        toolbarNavegacion.add(filler1);
        toolbarNavegacion.add(filler10);

        btnInicio.setBackground(new java.awt.Color(102, 102, 102));
        btnInicio.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnInicio.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/inicio.png"))); // NOI18N
        btnInicio.setText("Inicio");
        btnInicio.setFocusable(false);
        btnInicio.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btnInicio.setMargin(new java.awt.Insets(10, 14, 10, 14));
        btnInicio.setPreferredSize(new java.awt.Dimension(100, 15));
        toolbarNavegacion.add(btnInicio);

        btnAtras.setBackground(new java.awt.Color(102, 102, 102));
        btnAtras.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnAtras.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/atras.png"))); // NOI18N
        btnAtras.setText("Atrás");
        btnAtras.setFocusable(false);
        btnAtras.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btnAtras.setMargin(new java.awt.Insets(10, 14, 10, 14));
        btnAtras.setPreferredSize(new java.awt.Dimension(100, 15));
        btnAtras.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAtrasActionPerformed(evt);
            }
        });
        toolbarNavegacion.add(btnAtras);

        btnPlayPausa.setBackground(new java.awt.Color(0, 153, 51));
        btnPlayPausa.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnPlayPausa.setForeground(new java.awt.Color(255, 255, 255));
        btnPlayPausa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/play.png"))); // NOI18N
        btnPlayPausa.setText("Play");
        btnPlayPausa.setFocusable(false);
        btnPlayPausa.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btnPlayPausa.setMargin(new java.awt.Insets(10, 14, 10, 14));
        btnPlayPausa.setPreferredSize(new java.awt.Dimension(100, 15));
        btnPlayPausa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPlayPausaActionPerformed(evt);
            }
        });
        toolbarNavegacion.add(btnPlayPausa);

        btnReiniciar.setBackground(new java.awt.Color(230, 126, 34));
        btnReiniciar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnReiniciar.setForeground(new java.awt.Color(255, 255, 255));
        btnReiniciar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/repetir.png"))); // NOI18N
        btnReiniciar.setText("Reiniciar");
        btnReiniciar.setFocusable(false);
        btnReiniciar.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btnReiniciar.setMargin(new java.awt.Insets(10, 14, 10, 14));
        btnReiniciar.setPreferredSize(new java.awt.Dimension(115, 15));
        toolbarNavegacion.add(btnReiniciar);

        btnSiguiente.setBackground(new java.awt.Color(102, 102, 102));
        btnSiguiente.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnSiguiente.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/siguiente.png"))); // NOI18N
        btnSiguiente.setText("Siguiente");
        btnSiguiente.setFocusable(false);
        btnSiguiente.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btnSiguiente.setMargin(new java.awt.Insets(10, 14, 10, 14));
        btnSiguiente.setPreferredSize(new java.awt.Dimension(115, 15));
        btnSiguiente.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        toolbarNavegacion.add(btnSiguiente);

        btnFinal.setBackground(new java.awt.Color(102, 102, 102));
        btnFinal.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnFinal.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/final.png"))); // NOI18N
        btnFinal.setText("Final");
        btnFinal.setFocusable(false);
        btnFinal.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btnFinal.setMargin(new java.awt.Insets(10, 14, 10, 14));
        btnFinal.setPreferredSize(new java.awt.Dimension(100, 15));
        btnFinal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFinalActionPerformed(evt);
            }
        });
        toolbarNavegacion.add(btnFinal);
        toolbarNavegacion.add(filler9);
        toolbarNavegacion.add(filler2);

        panelControl.add(toolbarNavegacion, java.awt.BorderLayout.CENTER);

        getContentPane().add(panelControl, java.awt.BorderLayout.PAGE_END);

        splitPaneCentral.setBackground(new java.awt.Color(52, 73, 94));
        splitPaneCentral.setDividerLocation(680);
        splitPaneCentral.setDividerSize(25);
        splitPaneCentral.setContinuousLayout(false);
        splitPaneCentral.setEnabled(false);
        splitPaneCentral.setOneTouchExpandable(false);
        splitPaneCentral.setPreferredSize(new java.awt.Dimension(680, 715));

        panelTablero.setPreferredSize(new java.awt.Dimension(680, 715));
        panelTablero.setLayout(new java.awt.BorderLayout());

        labelTituloTablero.setBackground(new java.awt.Color(52, 73, 94));
        labelTituloTablero.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        labelTituloTablero.setForeground(new java.awt.Color(255, 255, 255));
        labelTituloTablero.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        labelTituloTablero.setText("TABLERO DE AJEDREZ");
        labelTituloTablero.setOpaque(true);
        labelTituloTablero.setPreferredSize(new java.awt.Dimension(680, 35));
        panelTablero.add(labelTituloTablero, java.awt.BorderLayout.PAGE_START);

        scrollTablero.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scrollTablero.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);
        scrollTablero.setPreferredSize(new java.awt.Dimension(680, 680));

        tableTablero.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        tableTablero.setForeground(new java.awt.Color(0, 0, 0));
        tableTablero.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                " A", " B", "C", " D", "E ", " F", " G", " H"
            }
        ));
        tableTablero.setEnabled(false);
        tableTablero.setPreferredSize(new java.awt.Dimension(640, 640));
        scrollTablero.setViewportView(tableTablero);

        panelTablero.add(scrollTablero, java.awt.BorderLayout.CENTER);

        splitPaneCentral.setLeftComponent(panelTablero);

        panelNotacion.setPreferredSize(new java.awt.Dimension(575, 575));
        panelNotacion.setLayout(new java.awt.BorderLayout());

        labelTituloNotacion.setBackground(new java.awt.Color(52, 73, 94));
        labelTituloNotacion.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        labelTituloNotacion.setForeground(new java.awt.Color(255, 255, 255));
        labelTituloNotacion.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        labelTituloNotacion.setText("NOTACIÓN DE LA PARTIDA");
        labelTituloNotacion.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        labelTituloNotacion.setOpaque(true);
        labelTituloNotacion.setPreferredSize(new java.awt.Dimension(575, 35));
        panelNotacion.add(labelTituloNotacion, java.awt.BorderLayout.PAGE_START);

        scrollNotacion.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scrollNotacion.setPreferredSize(new java.awt.Dimension(575, 680));

        jTextArea1.setEditable(false);
        jTextArea1.setBackground(new java.awt.Color(236, 240, 241));
        jTextArea1.setColumns(20);
        jTextArea1.setFont(new java.awt.Font("Monospaced", 0, 12)); // NOI18N
        jTextArea1.setForeground(new java.awt.Color(0, 0, 0));
        jTextArea1.setLineWrap(true);
        jTextArea1.setRows(5);
        jTextArea1.setText("Carga una partida para ver su notación...    ");
        jTextArea1.setWrapStyleWord(false);
        scrollNotacion.setViewportView(jTextArea1);

        panelNotacion.add(scrollNotacion, java.awt.BorderLayout.CENTER);

        splitPaneCentral.setRightComponent(panelNotacion);

        getContentPane().add(splitPaneCentral, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnFinalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFinalActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnFinalActionPerformed

    private void btnPlayPausaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPlayPausaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnPlayPausaActionPerformed

    private void btnAtrasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAtrasActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnAtrasActionPerformed

    private void btnCreditosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCreditosActionPerformed
        try {
            UIManager.setLookAndFeel(new FlatMacDarkLaf());
        } catch (Exception e) {
            logger.log(java.util.logging.Level.SEVERE, "Error al cargar FlatLaf", e);
        }

        // Crear y mostrar la ventana
        java.awt.EventQueue.invokeLater(() -> {
            new creditos().setVisible(true);
        });
    }//GEN-LAST:event_btnCreditosActionPerformed

    private void btnInfoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInfoActionPerformed
        ManualUsuario manual = new ManualUsuario(this, true);
        manual.setVisible(true);
    }//GEN-LAST:event_btnInfoActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new tablero().setVisible(true));
    }

    private void ajustarImagen(JLabel label, String ruta) {
        ImageIcon originalIcon = new ImageIcon(getClass().getResource(ruta));

        Image imagenEscalada = originalIcon.getImage().getScaledInstance(
                label.getWidth(),
                label.getHeight(),
                Image.SCALE_SMOOTH
        );
        Icon iconoEscalado = new ImageIcon(imagenEscalada);
        label.setIcon(iconoEscalado);
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAtras;
    private javax.swing.JButton btnCargar;
    private javax.swing.JButton btnCerrar;
    private javax.swing.JButton btnCreditos;
    private javax.swing.JButton btnFinal;
    private javax.swing.JButton btnInfo;
    private javax.swing.JButton btnInicio;
    private javax.swing.JButton btnPlayPausa;
    private javax.swing.JButton btnReiniciar;
    private javax.swing.JButton btnSiguiente;
    private javax.swing.Box.Filler filler1;
    private javax.swing.Box.Filler filler10;
    private javax.swing.Box.Filler filler11;
    private javax.swing.Box.Filler filler2;
    private javax.swing.Box.Filler filler3;
    private javax.swing.Box.Filler filler4;
    private javax.swing.Box.Filler filler5;
    private javax.swing.Box.Filler filler6;
    private javax.swing.Box.Filler filler7;
    private javax.swing.Box.Filler filler8;
    private javax.swing.Box.Filler filler9;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JLabel labelLogoAjedrez;
    private javax.swing.JLabel labelMovTexto;
    private javax.swing.JLabel labelNumeroMovimiento;
    private javax.swing.JLabel labelSeparador;
    private javax.swing.JLabel labelTitulo;
    private javax.swing.JLabel labelTituloNotacion;
    private javax.swing.JLabel labelTituloTablero;
    private javax.swing.JLabel labelTurno;
    private javax.swing.JLabel labelTurnoTexto;
    private javax.swing.JPanel panelControl;
    private javax.swing.JPanel panelInfo;
    private javax.swing.JPanel panelNotacion;
    private javax.swing.JPanel panelTablero;
    private javax.swing.JPanel panelTitulo;
    private javax.swing.JScrollPane scrollNotacion;
    private javax.swing.JScrollPane scrollTablero;
    private javax.swing.JSplitPane splitPaneCentral;
    private javax.swing.JTable tableTablero;
    private javax.swing.JToolBar toolbarGestion;
    private javax.swing.JToolBar toolbarNavegacion;
    // End of variables declaration//GEN-END:variables
}
