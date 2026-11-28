/**
 * Classe com as validações de entrada da calculadora.
 */
public class Utils {

    /**
     * Verifica se o operador é de uma operação científica (um operando só).
     *
     * @param operador texto digitado como operador
     * @return true para "s" (seno), "!" (fatorial) ou "i" (inverso)
     */
    public static boolean validarOperador(String operador) {
        return operador.equals("s") || operador.equals("!") || operador.equals("i");
    }

    /**
     * Verifica se o texto digitado é um número válido.
     *
     * @param operando texto digitado como operando
     * @return true se o texto puder ser convertido para double
     */
    public static boolean validarOperando(String operando) {
        if (operando == null || operando.isBlank()) {
            return false;
        }
        try {
            Double.parseDouble(operando);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
