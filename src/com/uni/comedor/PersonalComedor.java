package com.uni.comedor;

import java.util.Scanner;

public class PersonalComedor extends Persona {
    private String cargo, aniosServ, turno;

    public String pedirTodo(Scanner in, char tipo) {
        this.cargo = TLib.cargoDeTipo(tipo);
        String base = super.pedirBase(in);

        do {
            System.out.print(" - Años de servicio (0-40): ");
            aniosServ = in.nextLine().trim();
        } while (!(TLib.esEntero(aniosServ) && Integer.parseInt(aniosServ) >= 0 && Integer.parseInt(aniosServ) <= 40));

        do {
            System.out.print(" - Turno (M/T/N): ");
            turno = in.nextLine().trim().toUpperCase();
        } while (!(turno.equals("M") || turno.equals("T") || turno.equals("N")));

        return tipo + " | " + base + " | " + cargo + " | " + aniosServ + " | " + turno;
    }
}
