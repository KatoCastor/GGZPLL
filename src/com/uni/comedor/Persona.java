package com.uni.comedor;

import java.util.Scanner;

public class Persona {
    protected String dni, apeNom, fecNac, telefono, direccion, sexo, salario;

    public String pedirBase(Scanner in) {
        do {
            System.out.print(" - DNI (8 digitos): ");
            dni = in.nextLine().trim();
        } while (!(TLib.esEntero(dni) && dni.length()==8));

        do {
            System.out.print(" - Apellidos y Nombres: ");
            apeNom = in.nextLine().trim();
        } while (apeNom.length()<3 || apeNom.length()>40);

        do {
            System.out.print(" - Fecha de Nacimiento (dd/MM/yyyy, 1960..2006): ");
            fecNac = in.nextLine().trim();
        } while (!TLib.fechaOk(fecNac, 1960, 2006));

        do {
            System.out.print(" - Telefono (9 digitos): ");
            telefono = in.nextLine().trim();
        } while (!(TLib.esEntero(telefono) && telefono.length()==9));

        do {
            System.out.print(" - Direccion: ");
            direccion = in.nextLine().trim();
        } while (direccion.length()<5 || direccion.length()>60);

        do {
            System.out.print(" - Sexo (M/F): ");
            sexo = in.nextLine().trim().toUpperCase();
        } while (!(sexo.equals("M") || sexo.equals("F")));

        do {
            System.out.print(" - Salario (numero): ");
            salario = in.nextLine().trim();
        } while (!TLib.esDecimal(salario));

        return String.join(" | ", dni, apeNom, fecNac, telefono, direccion, sexo, salario);
    }
}
