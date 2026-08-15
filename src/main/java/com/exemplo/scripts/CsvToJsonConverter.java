package com.exemplo.scripts;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class CsvToJsonConverter {
    private static final ObjectMapper MAPPER = new ObjectMapper()
            .enable(SerializationFeature.INDENT_OUTPUT);

    public static void main(String[] args) {
        if (args.length < 1) {
            System.err.println("Uso: CsvToJsonConverter <arquivo.csv> [arquivo_saida.json]");
            System.exit(1);
        }
        Path inputPath = Paths.get(args[0]);
        Path outputPath = args.length > 1 ? Paths.get(args[1]) : null;

        try {
            List<String> lines = Files.readAllLines(inputPath);
            if (lines.isEmpty()) {
                System.err.println("Arquivo vazio.");
                return;
            }
            String[] headers = parseCsvLine(lines.get(0));
            List<Map<String, String>> records = new ArrayList<>();
            for (int i = 1; i < lines.size(); i++) {
                String[] values = parseCsvLine(lines.get(i));
                if (values.length != headers.length) {
                    System.err.printf("Linha %d tem %d campos, esperado %d. Ignorando.%n", i + 1, values.length, headers.length);
                    continue;
                }
                Map<String, String> record = new LinkedHashMap<>();
                for (int j = 0; j < headers.length; j++) {
                    record.put(headers[j], values[j]);
                }
                records.add(record);
            }
            String json = MAPPER.writeValueAsString(records);
            if (outputPath != null) {
                Files.writeString(outputPath, json);
                System.out.println("JSON salvo em " + outputPath);
            } else {
                System.out.println(json);
            }
        } catch (IOException e) {
            System.err.println("Erro ao processar arquivo: " + e.getMessage());
        }
    }

    private static String[] parseCsvLine(String line) {
        List<String> fields = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean inQuotes = false;
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (inQuotes) {
                if (c == '"') {
                    if (i + 1 < line.length() && line.charAt(i + 1) == '"') {
                        current.append('"');
                        i++;
                    } else {
                        inQuotes = false;
                    }
                } else {
                    current.append(c);
                }
            } else {
                if (c == '"') {
                    inQuotes = true;
                } else if (c == ',') {
                    fields.add(current.toString());
                    current.setLength(0);
                } else {
                    current.append(c);
                }
            }
        }
        fields.add(current.toString());
        return fields.toArray(new String[0]);
    }
}