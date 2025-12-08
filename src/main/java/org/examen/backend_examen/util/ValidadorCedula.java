package org.examen.backend_examen.util;
/**
 * autor: Jair Patiño
 * fecha: 07/12/2025
 * descripción: Clase utilitaria para validar la cédula
 ecuatoriana.
 */
public class ValidadorCedula {
    public static boolean esValida(String cedula) {
        if (cedula == null || cedula.length() != 10) return
                false;
        try {
            int tercerDigito =
                    Integer.parseInt(cedula.substring(2, 3));
            if (tercerDigito >= 6) return false; // Solo personas naturales
            int[] coeficientes = {2, 1, 2, 1, 2, 1, 2, 1, 2};
            int verificador =
                    Integer.parseInt(cedula.substring(9, 10));
            int suma = 0;
            for (int i = 0; i < 9; i++) {
                int valor = Integer.parseInt(cedula.substring(i,
                        i + 1)) * coeficientes[i];
                suma += (valor >= 10) ? valor - 9 : valor;
            }
            int digitoCalculado = (suma % 10 == 0) ? 0 : 10 -
                    (suma % 10);
            return digitoCalculado == verificador;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
