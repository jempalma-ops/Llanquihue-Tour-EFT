package utils;

/**
 * Clase encargada de validar el formato de un RUT.
 */
public class ValidadorRut {

    public static boolean validarRut(String rut) {

        // Comprobar que el RUT no esté vacío
        if (rut == null || rut.trim().isEmpty()) {
            return false;
        }

        // Eliminar puntos y guion
        rut = rut.replace(".", "").replace("-", "").trim().toUpperCase();

        // Comprobar que tenga al menos dos caracteres
        if (rut.length() < 2) {
            return false;
        }

        // Separar el cuerpo del RUT y su dígito verificador (char)
        String cuerpo = rut.substring(0, rut.length() - 1);
        char digitoVerificador = rut.charAt(rut.length() - 1);

        // Comprobar que el cuerpo contenga solo números
        try {
            Integer.parseInt(cuerpo);
        } catch (NumberFormatException e) {
            return false;
        }

        // Comprobar que el dígito verificador sea un número o K
        if (!Character.isDigit(digitoVerificador) && digitoVerificador != 'K') {
            return false;
        }

        return true;
    }

}