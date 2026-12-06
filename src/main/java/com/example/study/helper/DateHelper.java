package com.example.study.helper;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * HELPERS (Utilitários reutilizáveis)
 * Métodos estáticos para formatação e manipulação comum.
 */
public class DateHelper {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    public static String format(LocalDateTime dateTime) {
        if (dateTime == null) {
            return "";
        }
        return dateTime.format(FORMATTER);
    }
}
