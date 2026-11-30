package bloomandpetal;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public class CSVManager {
    public static List<String[]> read(String filePath) throws IOException {
        List<String[]> rows = new ArrayList<>();
        Path path = Paths.get(filePath);
        if (!Files.exists(path)) 
            return rows;
        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String line;
            boolean firstLine = true;
            while ((line = reader.readLine()) != null) {
                if (firstLine) {
                    firstLine = false;
                    if (line.startsWith("\uFEFF"))
                        line = line.substring(1);
                }
                if (!line.isBlank())
                    rows.add(parseLine(line));
            }
        }
        return rows;
    }

    public static void write(String filePath, String[] header, List<String[]> rows) throws IOException {
        Path path = Paths.get(filePath);
        if (path.getParent() != null)
            Files.createDirectories(path.getParent());
        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
            writer.write(toCsvLine(header));
            writer.newLine();
            for (String[] row : rows) {
                writer.write(toCsvLine(row));
                writer.newLine();
            }
        }
    }

    private static String toCsvLine(String[] values) {
        StringJoiner joiner = new StringJoiner(",");
        for (String value : values) {
            String safe = value == null ? "" : value;
            safe = safe.replace("\"", "\"\"");
            if (safe.contains(",") || safe.contains("\"") || safe.contains("\n"))
                safe = "\"" + safe + "\"";
            joiner.add(safe);
        }
        return joiner.toString();
    }

    private static String[] parseLine(String line) {
        List<String> values = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean quoted = false;
        for (int i = 0; i < line.length(); i++) {
            char ch = line.charAt(i);
            if (ch == '"') {
                if (quoted && i + 1 < line.length() && line.charAt(i + 1) == '"') {
                    current.append('"'); i++;
                } else quoted = !quoted;
            } else if (ch == ',' && !quoted) {
                values.add(current.toString()); current.setLength(0);
            } else current.append(ch);
        }
        values.add(current.toString());
        return values.toArray(new String[0]);
    }
}
