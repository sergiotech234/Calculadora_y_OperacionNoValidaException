public class TestCalculadora {
    public static void main(String[] args) {
        Calculadora calculadora = new Calculadora();

        // PRUEBA 1: SUMA
        try {
            System.out.println("Suma: " +
                    calculadora.calcular(10, 5, "suma"));

        } catch (OperacionNoValidaException e) {
            System.out.println(e.getMessage());
        }


        // PRUEBA 2: RESTA
        try {
            System.out.println("Resta: " +
                    calculadora.calcular(10, 5, "resta"));

        } catch (OperacionNoValidaException e) {
            System.out.println(e.getMessage());
        }


        // PRUEBA 3: MULTIPLICACION
        try {
            System.out.println("Multiplicacion: " +
                    calculadora.calcular(10, 5, "multiplicar"));

        } catch (OperacionNoValidaException e) {
            System.out.println(e.getMessage());
        }


        // PRUEBA 4: DIVISION
        try {
            System.out.println("Division: " +
                    calculadora.calcular(10, 5, "dividir"));

        } catch (OperacionNoValidaException e) {
            System.out.println(e.getMessage());
        }


        // PRUEBA 5: OPERACION INEXISTENTE
        try {
            System.out.println(calculadora.calcular(10, 5, "potencia"));

        } catch (OperacionNoValidaException e) {
            System.out.println("Error: " + e.getMessage());
        }


        // PRUEBA 6: DIVISION ENTRE CERO
        try {
            System.out.println(calculadora.calcular(10, 0, "dividir"));

        } catch (OperacionNoValidaException e) {
            System.out.println("Error: " + e.getMessage());

        } catch (ArithmeticException e) {
            System.out.println("Error: No se puede dividir entre cero.");
        }

    }
    /*
    * Primera pregunta
    * Porque con Exception comprueba la operacion y con RuntimeException no lo comprobaria
    *
    * Segunda pregunta
    * Porque la clase OperacionNoValidaException hereda de Expception y tendriamos que utilizar
    * try-catch o declarar throws en el método que la utiliza.
    *Tercera Pregunta
    *Porque ArithmeticException hereda de RuntimeException, por lo que es una excepción no
    *comprobada (unchecked exception). Java no obliga a capturarla ni declararla.
    * Cuarta Pregunta
    * La diferencia que hay es que throw lanza un excepcion mientras que throws Declara una posible excepción en la cabecera del método.
    */
}