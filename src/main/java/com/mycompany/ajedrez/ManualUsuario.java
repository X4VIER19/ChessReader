/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ajedrez;

import javax.swing.*;
import java.awt.*;
import javax.swing.event.HyperlinkEvent;

/**
 *
 * @author X4VIER19
 */
public class ManualUsuario extends javax.swing.JDialog {

    private static final String HTML_CONTENT = """
        <!DOCTYPE html>
        <html lang="es">
        <head>
            <meta charset="UTF-8">
            <style>
                body {
                    font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
                    background: linear-gradient(135deg, #2c3e50 0%, #34495e 100%);
                    color: #ecf0f1;
                    line-height: 1.6;
                    margin: 0;
                    padding: 20px;
                }
                
                .container {
                    max-width: 900px;
                    margin: 0 auto;
                }
                
                header {
                    background: linear-gradient(135deg, #34495e 0%, #2c3e50 100%);
                    padding: 30px;
                    text-align: center;
                    border-radius: 10px;
                    margin-bottom: 30px;
                    box-shadow: 0 5px 15px rgba(0, 0, 0, 0.3);
                }
                
                header h1 {
                    font-size: 2.2em;
                    margin-bottom: 10px;
                    color: #fff;
                }
                
                header .subtitle {
                    font-size: 1.1em;
                    color: #bdc3c7;
                    font-style: italic;
                }
                
                .section {
                    background: rgba(44, 62, 80, 0.8);
                    padding: 25px;
                    margin-bottom: 20px;
                    border-radius: 10px;
                    border-left: 5px solid #3498db;
                    box-shadow: 0 3px 10px rgba(0, 0, 0, 0.2);
                }
                
                h2 {
                    color: #3498db;
                    font-size: 1.8em;
                    margin-bottom: 15px;
                    display: flex;
                    align-items: center;
                    gap: 10px;
                }
                
                h3 {
                    color: #52c0e8;
                    font-size: 1.3em;
                    margin: 20px 0 10px 0;
                }
                
                .interface-item {
                    background: rgba(52, 73, 94, 0.6);
                    padding: 15px;
                    margin: 15px 0;
                    border-radius: 8px;
                    border-left: 3px solid #2ecc71;
                }
                
                .interface-item h4 {
                    color: #2ecc71;
                    margin-bottom: 8px;
                    font-size: 1.1em;
                }
                
                .step {
                    background: rgba(52, 73, 94, 0.6);
                    padding: 15px;
                    margin: 15px 0;
                    border-radius: 8px;
                    border-left: 3px solid #e67e22;
                }
                
                .step-number {
                    display: inline-block;
                    background: #e67e22;
                    color: white;
                    width: 30px;
                    height: 30px;
                    border-radius: 50%;
                    text-align: center;
                    line-height: 30px;
                    font-weight: bold;
                    margin-right: 10px;
                }
                
                .warning {
                    background: rgba(231, 76, 60, 0.2);
                    border-left: 4px solid #e74c3c;
                    padding: 15px;
                    margin: 15px 0;
                    border-radius: 5px;
                }
                
                .warning::before {
                    content: "⚠️ ";
                    font-size: 1.2em;
                    margin-right: 5px;
                }
                
                .info {
                    background: rgba(52, 152, 219, 0.2);
                    border-left: 4px solid #3498db;
                    padding: 15px;
                    margin: 15px 0;
                    border-radius: 5px;
                }
                
                .info::before {
                    content: "ℹ️ ";
                    font-size: 1.2em;
                    margin-right: 5px;
                }
                
                .code-block {
                    background: #1e272e;
                    color: #2ecc71;
                    padding: 15px;
                    border-radius: 5px;
                    font-family: 'Courier New', monospace;
                    overflow-x: auto;
                    margin: 15px 0;
                    border: 1px solid #34495e;
                }
                
                .button-example {
                    display: inline-block;
                    padding: 8px 15px;
                    margin: 5px;
                    border-radius: 5px;
                    font-weight: bold;
                    font-size: 0.9em;
                }
                
                .btn-blue { background: #3498db; color: white; }
                .btn-green { background: #27ae60; color: white; }
                .btn-orange { background: #e67e22; color: white; }
                .btn-red { background: #e74c3c; color: white; }
                .btn-gray { background: #666; color: white; }
                .btn-purple { background: #9b59b6; color: white; }
                
                ul, ol {
                    margin-left: 20px;
                    margin-top: 10px;
                }
                
                li {
                    margin-bottom: 8px;
                }
                
                .emoji {
                    font-size: 1.5em;
                    margin-right: 10px;
                }
            </style>
        </head>
        <body>
            <div class="container">
                <header>
                    <h1>♟️ Manual de Usuario</h1>
                    <div class="subtitle">Reproductor de Partidas de Ajedrez</div>
                </header>
                
                <!-- SECCIÓN 1: INTERFAZ DE USUARIO -->
                <div class="section">
                    <h2><span class="emoji">🖥️</span>Interfaz de Usuario</h2>
                    <p>El programa está dividido en diferentes áreas funcionales:</p>
                    
                    <div class="interface-item">
                        <h4>📋 Barra de Título</h4>
                        <p>Ubicada en la parte superior, muestra el nombre del programa y contiene:</p>
                        <ul>
                            <li><span class="button-example btn-blue">Botón de Créditos</span> - Información sobre los desarrolladores</li>
                            <li><span class="button-example btn-red">Botón Cerrar</span> - Cierra la aplicación</li>
                        </ul>
                    </div>
                    
                    <div class="interface-item">
                        <h4>🎮 Barra de Control Superior</h4>
                        <p>Contiene los botones principales de gestión:</p>
                        <ul>
                            <li><span class="button-example btn-blue">📁 Cargar</span> - Carga un archivo .txt con la partida</li>
                            <li><span class="button-example btn-purple">❓ Help</span> - Abre este manual de usuario</li>
                        </ul>
                    </div>
                    
                    <div class="interface-item">
                        <h4>♟️ Tablero de Ajedrez</h4>
                        <p>Panel izquierdo que muestra el tablero de 8x8 con las piezas. Las casillas alternan entre colores claros y oscuros simulando un tablero real.</p>
                        <div class="info">Las piezas se representan con símbolos Unicode: ♔♕♖♗♘♙ (blancas) y ♚♛♜♝♞♟ (negras)</div>
                    </div>
                    
                    <div class="interface-item">
                        <h4>📝 Panel de Notación</h4>
                        <p>Panel derecho que muestra el contenido del archivo de texto cargado con la notación algebraica de la partida.</p>
                    </div>
                    
                    <div class="interface-item">
                        <h4>🎯 Panel de Información</h4>
                        <p>Ubicado en la barra inferior derecha, muestra:</p>
                        <ul>
                            <li><strong>Movimiento:</strong> Número del movimiento actual / Total de movimientos</li>
                            <li><strong>Turno:</strong> Indica si le toca jugar a blancas (♔) o negras (♚)</li>
                        </ul>
                    </div>
                    
                    <div class="interface-item">
                        <h4>⏯️ Controles de Navegación</h4>
                        <p>Barra inferior central con botones para controlar la reproducción:</p>
                        <ul>
                            <li><span class="button-example btn-gray">⏮️ Inicio</span> - Va al estado inicial del tablero</li>
                            <li><span class="button-example btn-gray">⏪ Atrás</span> - Retrocede un movimiento</li>
                            <li><span class="button-example btn-green">▶️ Play</span> - Inicia/pausa la reproducción automática</li>
                            <li><span class="button-example btn-orange">🔄 Reiniciar</span> - Reinicia la partida desde el inicio</li>
                            <li><span class="button-example btn-gray">⏩ Siguiente</span> - Avanza un movimiento</li>
                            <li><span class="button-example btn-gray">⏭️ Final</span> - Va al último movimiento de la partida</li>
                        </ul>
                    </div>
                </div>
                
                <!-- SECCIÓN 2: GUÍA PASO A PASO -->
                <div class="section">
                    <h2><span class="emoji">📖</span>Guía Paso a Paso</h2>
                    
                    <h3>Cómo usar el programa:</h3>
                    
                    <div class="step">
                        <span class="step-number">1</span>
                        <strong>Iniciar el Programa</strong>
                        <p>Al abrir la aplicación, verás el tablero configurado con las piezas en su posición inicial estándar.</p>
                    </div>
                    
                    <div class="step">
                        <span class="step-number">2</span>
                        <strong>Cargar una Partida</strong>
                        <p>Haz clic en el botón <span class="button-example btn-blue">📁 Cargar</span></p>
                        <ul>
                            <li>Se abrirá un explorador de archivos</li>
                            <li>Selecciona un archivo .txt que contenga la notación de la partida</li>
                            <li>El programa mostrará un mensaje con la cantidad de movimientos encontrados</li>
                        </ul>
                    </div>
                    
                    <div class="step">
                        <span class="step-number">3</span>
                        <strong>Reproducir Automáticamente</strong>
                        <p>Para ver la partida de forma automática:</p>
                        <ul>
                            <li>Presiona el botón <span class="button-example btn-green">▶️ Play</span></li>
                            <li>Los movimientos se ejecutarán cada segundo</li>
                            <li>El botón cambiará a <span class="button-example btn-red">⏸ Pausar</span></li>
                            <li>Presiona nuevamente para detener la reproducción</li>
                        </ul>
                    </div>
                    
                    <div class="step">
                        <span class="step-number">4</span>
                        <strong>Navegar Manualmente</strong>
                        <p>Puedes moverte libremente por la partida usando:</p>
                        <ul>
                            <li><strong>Siguiente/Atrás:</strong> Avanza o retrocede un movimiento a la vez</li>
                            <li><strong>Inicio/Final:</strong> Salta al primer o último movimiento</li>
                            <li><strong>Reiniciar:</strong> Vuelve al inicio de la partida</li>
                        </ul>
                    </div>
                    
                    <div class="step">
                        <span class="step-number">5</span>
                        <strong>Observar el Tablero</strong>
                        <p>Mientras navegas por la partida:</p>
                        <ul>
                            <li>El tablero se actualiza mostrando la posición actual</li>
                            <li>El indicador de turno muestra qué jugador debe mover</li>
                            <li>El contador muestra en qué movimiento te encuentras</li>
                        </ul>
                    </div>
                    
                    <div class="warning">
                        <strong>Importante:</strong> Durante la reproducción automática, los botones de navegación se desactivan. Debes pausar primero para poder usarlos.
                    </div>
                </div>
                
                <!-- SECCIÓN 3: FORMATO DE ARCHIVO -->
                <div class="section">
                    <h2><span class="emoji">📄</span>Formato de Archivo</h2>
                    
                    <p>El programa acepta archivos de texto (.txt) con notación algebraica estándar de ajedrez.</p>
                    
                    <h3>Estructura del archivo:</h3>
                    
                    <div class="code-block">
1. e4 e5
2. Nf3 Nc6
3. Bb5 a6
4. Ba4 Nf6
5. O-O Be7
6. Re1 b5
7. Bb3 d6
8. c3 O-O
                    </div>
                    
                    <h3>Notación de piezas:</h3>
                    <ul>
                        <li><strong>K</strong> - Rey (King)</li>
                        <li><strong>Q</strong> - Reina (Queen)</li>
                        <li><strong>R</strong> - Torre (Rook)</li>
                        <li><strong>B</strong> - Alfil (Bishop)</li>
                        <li><strong>N</strong> - Caballo (Knight)</li>
                        <li><strong>Sin letra</strong> - Peón</li>
                    </ul>
                    
                    <h3>Notaciones especiales:</h3>
                    <ul>
                        <li><strong>O-O</strong> - Enroque corto</li>
                        <li><strong>O-O-O</strong> - Enroque largo</li>
                        <li><strong>x</strong> - Captura (ejemplo: Nxe5)</li>
                        <li><strong>+</strong> - Jaque</li>
                        <li><strong>#</strong> - Jaque mate</li>
                    </ul>
                    
                    <h3>Ejemplos de movimientos válidos:</h3>
                    <div class="code-block">
e4        (Peón a e4)
Nf3       (Caballo a f3)
Qd5       (Reina a d5)
Bxc6      (Alfil captura en c6)
Rfe1      (Torre de columna 'f' a e1)
R1e2      (Torre de fila 1 a e2)
exd5      (Peón de columna 'e' captura en d5)
                    </div>
                    
                    <div class="info">
                        <strong>Nota:</strong> El programa es flexible con el formato. Puede leer partidas con o sin numeración, y con diferentes separadores.
                    </div>
                </div>
                
                <!-- SECCIÓN 4: LIMITACIONES -->
                <div class="section">
                    <h2><span class="emoji">⚠️</span>Limitaciones del Programa</h2>
                    
                    <div class="warning">
                        <strong>Propósito del programa:</strong>
                        <p>Este programa está diseñado ÚNICAMENTE para <strong>reproducir y visualizar</strong> partidas de ajedrez. NO es un motor de ajedrez ni valida las reglas del juego.</p>
                    </div>
                    
                    <h3>Restricciones importantes:</h3>
                    
                    <div class="warning">
                        <strong>1. No valida movimientos legales</strong>
                        <p>El programa NO verifica si los movimientos son válidos según las reglas del ajedrez. Simplemente interpreta y ejecuta lo que está escrito en el archivo.</p>
                    </div>
                    
                    <div class="warning">
                        <strong>2. Requiere partidas pre-validadas</strong>
                        <p>Debes cargar partidas que ya hayan sido validadas y que cumplan con las reglas del ajedrez. Si cargas movimientos ilegales, el programa puede:</p>
                        <ul>
                            <li>Mostrar posiciones incorrectas</li>
                            <li>No ejecutar el movimiento correctamente</li>
                            <li>Generar errores inesperados</li>
                        </ul>
                    </div>
                    
                    <div class="warning">
                        <strong>3. Solo reproduce - no juega</strong>
                        <p>No puedes jugar ajedrez con este programa. No hay oponente, ni IA, ni modo de juego. Solo puedes visualizar partidas existentes.</p>
                    </div>
                    
                    <div class="warning">
                        <strong>4. Notación limitada</strong>
                        <p>El programa reconoce la notación algebraica estándar, pero puede tener problemas con:</p>
                        <ul>
                            <li>Anotaciones especiales o comentarios extensos</li>
                            <li>Variantes múltiples en el mismo archivo</li>
                            <li>Formatos de notación no estándar</li>
                        </ul>
                    </div>
                    
                    <div class="info">
                        <strong>Recomendación:</strong> Usa partidas de fuentes confiables como:
                        <ul>
                            <li>Bases de datos oficiales de ajedrez</li>
                            <li>Partidas exportadas de sitios web de ajedrez reconocidos</li>
                            <li>Archivos PGN convertidos a formato .txt con notación limpia</li>
                        </ul>
                    </div>
                    
                    <h3>Lo que SÍ hace el programa:</h3>
                    <ul>
                        <li>✅ Interpreta notación algebraica estándar</li>
                        <li>✅ Muestra la secuencia de movimientos visualmente</li>
                        <li>✅ Permite navegar hacia adelante y atrás en la partida</li>
                        <li>✅ Reproduce automáticamente con pausa entre movimientos</li>
                        <li>✅ Muestra qué jugador tiene el turno</li>
                        <li>✅ Cuenta y muestra el número de movimientos</li>
                    </ul>
                    
                    <h3>Lo que NO hace el programa:</h3>
                    <ul>
                        <li>❌ No valida si los movimientos son legales</li>
                        <li>❌ No detecta jaque, jaque mate o tablas</li>
                        <li>❌ No permite jugar o crear partidas nuevas</li>
                        <li>❌ No incluye motor de análisis o evaluación</li>
                        <li>❌ No verifica capturas al paso (en passant)</li>
                        <li>❌ No valida promoción de peones correctamente</li>
                        <li>❌ No aplica reglas especiales (repetición, 50 movimientos, etc.)</li>
                    </ul>
                </div>
                
                <!-- PIE DE PÁGINA -->
                <div class="section" style="text-align: center; border-left: none; background: rgba(44, 62, 80, 0.5);">
                    <p style="font-size: 0.9em; color: #95a5a6;">
                        <strong>AJEDREZ - Reproductor de Partidas</strong><br>
                        Desarrollado con Java Swing<br>
                        © 2024 - Todos los derechos reservados
                    </p>
                </div>
            </div>
        </body>
        </html>
        """;

    /**
     * Creates new form ManualUsuario
     */
    public ManualUsuario(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        Image icono = Toolkit.getDefaultToolkit().getImage(getClass().getResource("/imagenes/Ajedrez_nombre.png"));
        setIconImage(icono);
        configurarVentana();
        cargarContenidoHTML();
    }

    private void configurarVentana() {
        setTitle("Manual de Usuario - Reproductor de Ajedrez");
        setSize(950, 700);
        setLocationRelativeTo(null);
        setResizable(true);
    }

    private void cargarContenidoHTML() {
        editorPaneManual.setContentType("text/html");
        editorPaneManual.setText(HTML_CONTENT);
        editorPaneManual.setCaretPosition(0); // Scroll al inicio

        // Hacer que los enlaces no sean clickeables (opcional)
        editorPaneManual.addHyperlinkListener((HyperlinkEvent e) -> {
            if (e.getEventType() == HyperlinkEvent.EventType.ACTIVATED) {
                // No hacer nada o abrir en navegador si lo deseas
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        panelPrincipal = new javax.swing.JPanel();
        scrollPane = new javax.swing.JScrollPane();
        editorPaneManual = new javax.swing.JEditorPane();
        panelBotones = new javax.swing.JPanel();
        btnCerrar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        panelPrincipal.setLayout(new java.awt.BorderLayout());

        editorPaneManual.setEditable(false);
        editorPaneManual.setContentType("text/html");
        scrollPane.setViewportView(editorPaneManual);

        panelPrincipal.add(scrollPane, java.awt.BorderLayout.CENTER);

        panelBotones.setBackground(new java.awt.Color(44, 62, 80));
        panelBotones.setPreferredSize(new java.awt.Dimension(950, 60));

        btnCerrar.setBackground(new java.awt.Color(52, 152, 219));
        btnCerrar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnCerrar.setForeground(java.awt.Color.white);
        btnCerrar.setText("Cerrar");
        btnCerrar.setPreferredSize(new java.awt.Dimension(120, 40));
        btnCerrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCerrarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelBotonesLayout = new javax.swing.GroupLayout(panelBotones);
        panelBotones.setLayout(panelBotonesLayout);
        panelBotonesLayout.setHorizontalGroup(
                panelBotonesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelBotonesLayout.createSequentialGroup()
                                .addContainerGap(815, Short.MAX_VALUE)
                                .addComponent(btnCerrar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(15, 15, 15))
        );
        panelBotonesLayout.setVerticalGroup(
                panelBotonesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(panelBotonesLayout.createSequentialGroup()
                                .addGap(10, 10, 10)
                                .addComponent(btnCerrar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(10, Short.MAX_VALUE))
        );

        panelPrincipal.add(panelBotones, java.awt.BorderLayout.PAGE_END);

        getContentPane().add(panelPrincipal, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>                        

    private void btnCerrarActionPerformed(java.awt.event.ActionEvent evt) {
        dispose();
    }

    // Variables declaration - do not modify                     
    private javax.swing.JButton btnCerrar;
    private javax.swing.JEditorPane editorPaneManual;
    private javax.swing.JPanel panelBotones;
    private javax.swing.JPanel panelPrincipal;
    private javax.swing.JScrollPane scrollPane;
    // End of variables declaration
}
