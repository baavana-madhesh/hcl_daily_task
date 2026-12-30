package com.example.assignment10.factory;

import java.util.Locale;

public final class ReportFactory {
    private ReportFactory() { }
    public static Report create(String type) {
        if (type == null) throw new IllegalArgumentException("Report type is required");
        return switch (type.toUpperCase(Locale.ROOT)) {
            case "PDF" -> new PdfReport();
            case "CSV" -> new CsvReport();
            default -> throw new IllegalArgumentException("Unsupported report type: " + type);
        };
    }
}
