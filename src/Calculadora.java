public class Calculadora {
    public int calcular(int a, int b,String operacion)
    throws OperacionNoValidaException{
        switch (operacion){
            case "suma":
                return a+b;

            case "resta":
                return a-b;

            case "multiplicar":
                return a*b;

            case "dividir":
                return a/b;

            default:
                throw new OperacionNoValidaException(
                        "Operacion no valida: " + operacion
                );
        }
    }
}
