/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public final class Formatter {

    private static final DateTimeFormatter OUT_DT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")
                    .withLocale(Locale.getDefault());

    private Formatter() {}

    /** "2024-05-09T12:34:56Z" -> "2024-05-09 06:34" (según zona local) */
    public static String isoToLocalDateTime(String iso) {
        if (iso == null || iso.isBlank()) return "—";
        try {
            var odt = OffsetDateTime.parse(iso);
            var local = odt.atZoneSameInstant(ZoneId.systemDefault());
            return local.format(OUT_DT);
        } catch (Exception e) {
            return iso; // en caso de formato raro, devuelve crudo
        }
    }

    /** Da formato humano a conteos: 950 => "950", 1200 => "1.2K", 1_500_000 => "1.5M" */
    public static String humanCount(long n) {
        if (n < 1000) return String.valueOf(n);
        if (n < 1_000_000) return trim1(n / 1000.0) + "K";
        if (n < 1_000_000_000) return trim1(n / 1_000_000.0) + "M";
        return trim1(n / 1_000_000_000.0) + "B";
    }

    private static String trim1(double v) {
        String s = String.format(Locale.US, "%.1f", v);
        return s.endsWith(".0") ? s.substring(0, s.length() - 2) : s;
    }

    /** "texto muy largo..." si supera maxLen (mínimo 3) */
    public static String ellipsize(String s, int maxLen) {
        if (s == null) return "—";
        if (maxLen <= 3 || s.length() <= maxLen) return s;
        return s.substring(0, maxLen - 3) + "...";
    }

    /** Devuelve s o "—" si viene null/blank */
    public static String orDash(String s) {
        return (s == null || s.isBlank()) ? "—" : s;
    }

    /** Formatea un ZonedDateTime con el patrón local usado por la app */
    public static String format(ZonedDateTime zdt) {
        if (zdt == null) return "—";
        return zdt.format(OUT_DT);
    }
}