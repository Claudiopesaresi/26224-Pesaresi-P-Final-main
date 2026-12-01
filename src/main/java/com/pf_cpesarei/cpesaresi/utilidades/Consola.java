package com.pf_cpesarei.cpesaresi.utilidades;

import java.io.IOException;
import java.util.Scanner;

public final class Consola {

    // Clase de utilidades: no se instancia.
    private Consola() {}

    /**
     * Muestra "Presione una tecla para continuar..." y espera cualquier tecla (sin ENTER).
     * Si no se puede detectar una tecla suelta, muestra "Presione ENTER..." y espera ENTER.
     */
    public static void pausar(Scanner sc) {
        System.out.println();

        if (System.console() != null) {
            System.out.print("Presione una tecla para continuar...");
            System.out.flush();
            if (ejecutarEnCmd("pause >nul") == 0) {
                System.out.println();
                return;
            }
        }

        // Esperar ENTER con el mismo Scanner que usa el resto del programa.
        System.out.print("Presione ENTER para continuar...");
        System.out.flush();
        if (sc.hasNextLine()) {
            sc.nextLine();
        }
    }

    /** Limpia la pantalla de la consola y deja el cursor arriba a la izquierda. */
    public static void limpiar() {
        ejecutarEnCmd("cls");
    }

    /**
     * Limpiar pantalla
     * Ejecuta un comando de cmd.exe usando la misma consola que el programa.
     *
     * @return el código de salida del comando, o -1 si no se pudo ejecutar.
     */
    private static int ejecutarEnCmd(String comando) {
        try {
            return new ProcessBuilder("cmd", "/c", comando).inheritIO().start().waitFor();
        } catch (IOException e) {
            return -1;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return -1;
        }
    }
}
