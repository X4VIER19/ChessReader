/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ajedrez;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 * @author X4VIER19
 */
public class AnalizarPartida {
    private List<String> movimientos;

    public AnalizarPartida() {
        this.movimientos = new ArrayList<>();
    }

    public void parsearPartida(String textoPartida) {
        movimientos.clear();

        Pattern pattern = Pattern.compile("([NBRQK]?[a-h]?[1-8]?x?[a-h][1-8][+#]?|O-O-O|O-O)");
        Matcher matcher = pattern.matcher(textoPartida);

        while (matcher.find()) {
            movimientos.add(matcher.group(1));
        }
    }

    public List<String> getMovimientos() {
        return movimientos;
    }

    public int getCantidadMovimientos() {
        return movimientos.size();
    }

    public String getMovimiento(int indice) {
        if (indice >= 0 && indice < movimientos.size()) {
            return movimientos.get(indice);
        }
        return null;
    }

    public int[] notacionACoordenadas(String notacion) {
        char columna = notacion.charAt(notacion.length() - 2);
        char fila = notacion.charAt(notacion.length() - 1);

        int col = columna - 'a';
        int row = 8 - Character.getNumericValue(fila);

        return new int[]{row, col};
    }

    public InfoMovimiento analizarMovimiento(String movimiento, int numeroMovimiento) {
        InfoMovimiento info = new InfoMovimiento();

        // Guardar movimiento original para debugging
        String movimientoOriginal = movimiento;

        String movimientoLimpio = movimiento.replace("+", "").replace("#", "");
        info.esJaque = movimiento.contains("+");
        info.esJaqueMate = movimiento.contains("#");
        info.esCaptura = movimiento.contains("x");

        info.esBlanca = (numeroMovimiento % 2 == 0);

        // Enroques
        if (movimiento.equals("O-O")) {
            info.esEnroqueCorto = true;
            info.tipoPieza = 'K';
            return info;
        } else if (movimiento.equals("O-O-O")) {
            info.esEnroqueLargo = true;
            info.tipoPieza = 'K';
            return info;
        }

        // Quitar la 'x' de captura DESPUÉS de verificar los enroques
        movimientoLimpio = movimientoLimpio.replace("x", "");

        // Piezas mayores (no peones)
        if (Character.isUpperCase(movimientoLimpio.charAt(0))) {
            info.tipoPieza = movimientoLimpio.charAt(0);

            // El destino siempre son los últimos 2 caracteres
            if (movimientoLimpio.length() >= 3) {
                info.destino = movimientoLimpio.substring(movimientoLimpio.length() - 2);
            } else {
                // Error: movimiento muy corto
                System.err.println("Error: Movimiento inválido (muy corto): " + movimientoOriginal);
                return info;
            }

            // Verificar información adicional entre la pieza y el destino
            // Ejemplo: Nbxd2 (limpio: Nbd2) -> después de quitar 'N' y 'd2' queda 'b'
            if (movimientoLimpio.length() > 3) {
                String infoAdicional = movimientoLimpio.substring(1, movimientoLimpio.length() - 2);

                if (infoAdicional.length() == 1) {
                    char c = infoAdicional.charAt(0);
                    if (Character.isLetter(c) && c >= 'a' && c <= 'h') {
                        // Es una columna (a-h)
                        info.columnaOrigen = c;
                    } else if (Character.isDigit(c)) {
                        // Es una fila (1-8)
                        info.filaOrigen = c;
                    }
                } else if (infoAdicional.length() == 2) {
                    // Caso raro: se especifica tanto fila como columna (ej: Nb1d2)
                    if (Character.isLetter(infoAdicional.charAt(0))) {
                        info.columnaOrigen = infoAdicional.charAt(0);
                    }
                    if (Character.isDigit(infoAdicional.charAt(1))) {
                        info.filaOrigen = infoAdicional.charAt(1);
                    }
                }
            }
        } else {
            // Es un peón
            info.tipoPieza = 'P';

            if (info.esCaptura && movimientoLimpio.length() >= 3) {
                // Captura de peón: el primer carácter es la columna origen
                // Ejemplo: exd4 -> 'e' es columna origen, 'd4' es destino
                info.columnaOrigen = movimientoLimpio.charAt(0);
                info.destino = movimientoLimpio.substring(movimientoLimpio.length() - 2);
            } else if (movimientoLimpio.length() >= 2) {
                // Movimiento simple de peón
                info.destino = movimientoLimpio;
            } else {
                System.err.println("Error: Movimiento de peón inválido: " + movimientoOriginal);
                return info;
            }
        }

        // Convertir destino a coordenadas
        if (info.destino != null && info.destino.length() == 2) {
            try {
                info.coordDestino = notacionACoordenadas(info.destino);
            } catch (Exception e) {
                System.err.println("Error al convertir notación '" + info.destino
                        + "' del movimiento: " + movimientoOriginal);
                e.printStackTrace();
            }
        } else {
            System.err.println("Error: Destino inválido '" + info.destino
                    + "' en movimiento: " + movimientoOriginal);
        }

        return info;
    }

    public static class InfoMovimiento {

        public char tipoPieza;           // 'P', 'N', 'B', 'R', 'Q', 'K'
        public String destino;           // "e4", "f3", etc.
        public int[] coordDestino;       // [row, col]
        public Character columnaOrigen;  // 'a', 'b', etc. (si se especifica)
        public Character filaOrigen;     // '1', '2', etc. (si se especifica)
        public boolean esBlanca;         // true = blancas, false = negras
        public boolean esCaptura;        // true si es captura (x)
        public boolean esJaque;          // true si es jaque (+)
        public boolean esJaqueMate;      // true si es jaque mate (#)
        public boolean esEnroqueCorto;   // true si es O-O
        public boolean esEnroqueLargo;   // true si es O-O-O
    }
}
