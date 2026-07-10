/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ajedrez;

import javax.swing.table.DefaultTableModel;

/**
 *
 * @author X4VIER19
 */
public class EstadoTablero {

    private String[][] piezas;

    /**
     * Constructor que captura el estado actual del tablero
     *
     * @param model El modelo de la tabla del tablero
     */
    public EstadoTablero(DefaultTableModel model) {
        piezas = new String[8][8];

        // Copiar todas las posiciones del tablero
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Object valor = model.getValueAt(row, col);
                piezas[row][col] = (valor == null) ? "" : valor.toString();
            }
        }
    }

    /**
     * Restaura el estado guardado al tablero
     *
     * @param model El modelo de la tabla donde restaurar
     */
    public void restaurar(DefaultTableModel model) {
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                model.setValueAt(piezas[row][col], row, col);
            }
        }
    }

    /**
     * Crea una copia profunda de este estado
     *
     * @return Una nueva instancia con el mismo estado
     */
    public EstadoTablero copiar() {
        EstadoTablero copia = new EstadoTablero(null);
        copia.piezas = new String[8][8];

        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                copia.piezas[row][col] = this.piezas[row][col];
            }
        }

        return copia;
    }

    // Constructor privado para el método copiar
    private EstadoTablero(Object dummy) {
        // Constructor vacío para copiar
    }
}
