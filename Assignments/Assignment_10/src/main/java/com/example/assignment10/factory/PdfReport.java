package com.example.assignment10.factory;

public class PdfReport implements Report {
    @Override public String generate(String content) { return "PDF report: " + content; }
}
