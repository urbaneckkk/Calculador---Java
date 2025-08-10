package main;

/**
 * Classe que implementa as operações básicas da calculadora.
 */
public class Calculadora {

    /**
     * Soma dois números.
     */
    public double soma(double a, double b) {
        return a + b;
    }

    /**
     * Subtrai b de a.
     */
    public double subtrai(double a, double b) {
        return a - b;
    }

    /**
     * Multiplica dois números.
     */
    public double multiplica(double a, double b) {
        return a * b;
    }

    /**
     * Divide a por b.
     * @throws ArithmeticException se b for zero
     */
    public double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Divisão por zero");
        }
        return a / b;
    }
}
