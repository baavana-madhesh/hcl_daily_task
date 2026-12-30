package com.example.assignment10.factory;

public class CsvReport implements Report {
    @Override public String generate(String content) { return "CSV report\ncontent\n" + content; }
}
