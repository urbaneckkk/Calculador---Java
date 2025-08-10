package test;

import main.Calculadora;

/**
 * Testes unitários para a classe Calculadora.
 */
public class CalculadoraTest {

    Calculadora calc = new Calculadora();

    @Test
    public void testSoma() {
        assertEquals(5, calc.soma(2, 3));
    }

    private void assertEquals(int i, double soma) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'assertEquals'");
    }

    @Test
    public void testSubtrai() {
        assertEquals(2, calc.subtrai(5, 3));
    }

    @Test
    public void testMultiplica() {
        assertEquals(6, calc.multiplica(2, 3));
    }

    @Test
    public void testDivide() {
        assertEquals(2, calc.divide(6, 3));
    }
}
