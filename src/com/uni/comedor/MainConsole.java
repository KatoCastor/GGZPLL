package com.uni.comedor;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Scanner;

public class MainConsole {
    private static final Path DATA = Path.of("DATOS.TXT");

    public static void main(String[] args) throws IOException {
        Scanner in = new Scanner(System.in);
        String seguir;

        do {
            System.out.println("=================================================");
            System.out.println("  REGISTRO PERSONAL - COMEDOR UNIVERSITARIO (UNI)");
            System.out.println("  1) Cocinero  2) Nutricionista  3) Almacen");
            System.out.println("  4) Caja      5) Limpieza");
            System.out.println("=================================================");

            String sTipo;
            do {
                System.out.print(" - Tipo de Personal (1-5): ");
                sTipo = in.nextLine().trim();
            } while (!sTipo.matches("[1-5]"));
            char tipo = sTipo.charAt(0);

            PersonalComedor p = new PersonalComedor();
            String linea = p.pedirTodo(in, tipo);

            TLib.appendLinea(DATA, linea);
            System.out.println("Guardado en DATOS.TXT");
            System.out.print("¿Desea registrar otro? (S/N): ");
            seguir = in.nextLine().trim();

        } while (!seguir.equalsIgnoreCase("N"));

        System.out.println("Fin del registro.");
    }
}
