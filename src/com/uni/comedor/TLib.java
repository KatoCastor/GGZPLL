package com.uni.comedor;

import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class TLib {
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd/MM/uuuu");

    public static boolean esEntero(String s) {
        return s != null && s.matches("\\d+");
    }
    public static boolean esDecimal(String s) {
        return s != null && s.matches("\\d+(\\.\\d+)?");
    }
    public static boolean fechaOk(String s, int minYear, int maxYear) {
        try {
            LocalDate d = LocalDate.parse(s, FMT);
            int y = d.getYear();
            return y >= minYear && y <= maxYear;
        } catch (Exception e) {
            return false;
        }
    }
    public static void appendLinea(Path file, String linea) throws IOException {
        Files.writeString(file, linea + System.lineSeparator(),
                Files.exists(file) ? StandardOpenOption.APPEND : StandardOpenOption.CREATE);
    }
    public static String cargoDeTipo(char t) {
        return switch (t) {
            case '1' -> "COCINERO";
            case '2' -> "NUTRICIONISTA";
            case '3' -> "ALMACEN";
            case '4' -> "CAJA";
            case '5' -> "LIMPIEZA";
            default -> "OTRO";
        };
    }
}
