package main;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Calculadora gráfica básica com operações +, -, *, /.
 * Interface construída com Swing.
 */
public class CalculadoraGUI extends JFrame {

    private JTextField display;

    private double valor1 = 0;
    private String operador = "";
    private boolean novoNumero = true;

    private Calculadora calculadora = new Calculadora();

    /**
     * Construtor da calculadora, configura a interface.
     */
    public CalculadoraGUI() {
        setTitle("Calculadora Básica");
        setSize(300, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        criarInterface();
    }

    /**
     * Cria a interface gráfica com botões e display.
     */
    private void criarInterface() {
        display = new JTextField("0");
        display.setFont(new Font("Arial", Font.BOLD, 28));
        display.setEditable(false);
        display.setHorizontalAlignment(SwingConstants.RIGHT);
        display.setBackground(Color.BLACK);
        display.setForeground(Color.GREEN);

        JPanel painelBotoes = new JPanel(new GridLayout(5, 4, 5, 5));

        String[] botoes = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", ".", "=", "+",
                "C"
        };

        for (String texto : botoes) {
            JButton botao = new JButton(texto);
            botao.setFont(new Font("Arial", Font.BOLD, 22));
            // Cores diferentes para operadores
            if ("+-*/=".contains(texto)) {
                botao.setBackground(new Color(255, 165, 0)); // laranja
                botao.setForeground(Color.WHITE);
            } else if ("C".equals(texto)) {
                botao.setBackground(Color.RED);
                botao.setForeground(Color.WHITE);
            } else {
                botao.setBackground(Color.DARK_GRAY);
                botao.setForeground(Color.WHITE);
            }

            botao.addActionListener(this::botaoPressionado);
            painelBotoes.add(botao);
        }

        setLayout(new BorderLayout(5, 5));
        add(display, BorderLayout.NORTH);
        add(painelBotoes, BorderLayout.CENTER);
        getRootPane().setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    }

    /**
     * Método chamado ao clicar em um botão.
     * @param e Evento de clique
     */
    private void botaoPressionado(ActionEvent e) {
        String comando = ((JButton)e.getSource()).getText();

        if ("0123456789.".contains(comando)) {
            if (novoNumero) {
                display.setText(comando.equals(".") ? "0." : comando);
                novoNumero = false;
            } else if (!(comando.equals(".") && display.getText().contains("."))) {
                display.setText(display.getText() + comando);
            }
        } else if ("+-*/".contains(comando)) {
            calcular();
            operador = comando;
            novoNumero = true;
        } else if ("=".equals(comando)) {
            calcular();
            operador = "";
            novoNumero = true;
        } else if ("C".equals(comando)) {
            valor1 = 0;
            operador = "";
            display.setText("0");
            novoNumero = true;
        }
    }

    /**
     * Realiza o cálculo de acordo com o operador.
     */
    private void calcular() {
        double valor2 = Double.parseDouble(display.getText());

        try {
            switch (operador) {
                case "+":
                    valor1 = calculadora.soma(valor1, valor2);
                    break;
                case "-":
                    valor1 = calculadora.subtrai(valor1, valor2);
                    break;
                case "*":
                    valor1 = calculadora.multiplica(valor1, valor2);
                    break;
                case "/":
                    valor1 = calculadora.divide(valor1, valor2);
                    break;
                default:
                    valor1 = valor2;
            }
            display.setText(Double.toString(valor1));
        } catch (ArithmeticException ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            display.setText("0");
            valor1 = 0;
            operador = "";
            novoNumero = true;
        }
    }

    /**
     * Método principal para iniciar a calculadora.
     * @param args Argumentos de linha de comando
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new CalculadoraGUI().setVisible(true);
        });
    }
}
