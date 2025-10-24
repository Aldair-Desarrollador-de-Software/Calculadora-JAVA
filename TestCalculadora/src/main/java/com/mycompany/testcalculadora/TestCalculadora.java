package com.mycompany.testcalculadora;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TestCalculadora extends JFrame implements ActionListener {
    private JTextField pantalla;
    private String operacionActual = "";
    private double resultado = 0;

    public TestCalculadora() {
        // Configuración de la ventana
        setTitle("Calculadora");
        setSize(300, 430);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(new Color(88, 39, 128)); // fondo morado

        // Panel principal
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(new Color(88, 39, 128));

        // Pantalla
        pantalla = new JTextField("0");
        pantalla.setEditable(false);
        pantalla.setHorizontalAlignment(JTextField.RIGHT);
        pantalla.setBackground(new Color(108, 39, 128));
        pantalla.setForeground(Color.WHITE);
        pantalla.setFont(new Font("Helvetica", Font.BOLD, 36));
        pantalla.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        panel.add(pantalla, BorderLayout.NORTH);

        // Panel de botones
        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new GridLayout(5, 4, 5, 5));
        panelBotones.setBackground(new Color(88, 39, 128));
        panelBotones.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Botones como en la imagen
        String[] botones = {
            "C", "+/-", "%", "÷",
            "7", "8", "9", "×",
            "4", "5", "6", "−",
            "1", "2", "3", "+",
            "0", ".", "=", ""
        };

        for (String texto : botones) {
            if (texto.equals("")) {
                panelBotones.add(new JLabel()); // espacio vacío
                continue;
            }

            JButton boton = new JButton(texto);
            boton.setFocusPainted(false);
            boton.setFont(new Font("Helvetica", Font.BOLD, 18));

            // Colores personalizados
            if ("÷×−+=C+/-%".contains(texto)) {
                boton.setBackground(new Color(255, 149, 0)); // Naranja
                boton.setForeground(Color.WHITE);
            } else {
                boton.setBackground(new Color(140, 78, 196)); // Morado oscuro
                boton.setForeground(Color.WHITE);
            }

            boton.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            boton.addActionListener(this);
            panelBotones.add(boton);
        }

        panel.add(panelBotones, BorderLayout.CENTER);
        add(panel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String comando = e.getActionCommand();

        switch (comando) {
            case "C":
                operacionActual = "";
                resultado = 0;
                pantalla.setText("0");
                break;
            case "=":
                try {
                    resultado = evaluaExpresion(operacionActual
                            .replace("×", "*")
                            .replace("÷", "/")
                            .replace("−", "-"));
                    pantalla.setText(String.valueOf(resultado));
                    operacionActual = String.valueOf(resultado);
                } catch (Exception ex) {
                    pantalla.setText("Error");
                    operacionActual = "";
                }
                break;
            case "+/-":
                if (!operacionActual.isEmpty() && !operacionActual.startsWith("-")) {
                    operacionActual = "-" + operacionActual;
                } else if (operacionActual.startsWith("-")) {
                    operacionActual = operacionActual.substring(1);
                }
                pantalla.setText(operacionActual);
                break;
            default:
                operacionActual += comando;
                pantalla.setText(operacionActual);
        }
    }

    private double evaluaExpresion(String expresion) {
        return new Object() {
            int pos = -1, ch;

            void nextChar() {
                ch = (++pos < expresion.length()) ? expresion.charAt(pos) : -1;
            }

            boolean eat(int charToEat) {
                while (ch == ' ') nextChar();
                if (ch == charToEat) {
                    nextChar();
                    return true;
                }
                return false;
            }

            double parse() {
                nextChar();
                double x = parseExpression();
                if (pos < expresion.length()) throw new RuntimeException("Unexpected: " + (char) ch);
                return x;
            }

            double parseExpression() {
                double x = parseTerm();
                for (; ; ) {
                    if (eat('+')) x += parseTerm();
                    else if (eat('-')) x -= parseTerm();
                    else return x;
                }
            }

            double parseTerm() {
                double x = parseFactor();
                for (; ; ) {
                    if (eat('*')) x *= parseFactor();
                    else if (eat('/')) x /= parseFactor();
                    else return x;
                }
            }

            double parseFactor() {
                if (eat('+')) return parseFactor();
                if (eat('-')) return -parseFactor();

                double x;
                int startPos = this.pos;
                if (eat('(')) {
                    x = parseExpression();
                    eat(')');
                } else if ((ch >= '0' && ch <= '9') || ch == '.') {
                    while ((ch >= '0' && ch <= '9') || ch == '.') nextChar();
                    x = Double.parseDouble(expresion.substring(startPos, this.pos));
                } else {
                    throw new RuntimeException("Unexpected: " + (char) ch);
                }

                return x;
            }
        }.parse();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(TestCalculadora::new);
    }
}
