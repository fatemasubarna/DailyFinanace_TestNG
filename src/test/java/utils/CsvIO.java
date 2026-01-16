package utils;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVPrinter;
import org.apache.commons.csv.CSVRecord;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.locks.ReentrantLock;

public final class CsvIO {
    public static final Path Register_USERS_CSV = Paths.get("./src/test/resources/userRegister.csv");

    private static final ReentrantLock WRITE_LOCK = new ReentrantLock();

    /**
     * Format for reading a CSV that has the first row as header.
     */
    private static CSVFormat readFormatWithHeader() {
        return CSVFormat.DEFAULT.builder()
                .setHeader()                 // header from first record
                .setSkipHeaderRecord(true)   // and skip it during iteration
                .setIgnoreSurroundingSpaces(true)
                .setTrim(true)
                .get();
    }

    /**
     * Basic write format (no header by default).
     */
    private static CSVFormat writeFormatNoHeader() {
        return CSVFormat.DEFAULT.builder().get();
    }

    /**
     * Read entire CSV into Object[][] for TestNG, selecting given columns by name.
     */
    public static Object[][] readCsvAsObjectArray(Path path, String... columns) {
        if (!Files.exists(path)) {
            throw new IllegalArgumentException("CSV not found: " + path);
        }

        try (Reader r = Files.newBufferedReader(path, StandardCharsets.UTF_8);
             CSVParser parser = readFormatWithHeader().parse(r)) {

            // Validate headers exist
            Map<String, Integer> headerMap = parser.getHeaderMap();
            for (String col : columns) {
                if (!headerMap.containsKey(col)) {
                    throw new IllegalArgumentException("Missing column in CSV header: " + col);
                }
            }

            List<Object[]> rows = new ArrayList<>();
            for (CSVRecord rec : parser) {
                Object[] row = new Object[columns.length];
                for (int i = 0; i < columns.length; i++) {
                    row[i] = rec.get(columns[i]);
                }
                rows.add(row);
            }
            return rows.toArray(new Object[0][]);

        } catch (IOException e) {
            throw new UncheckedIOException("Failed reading CSV: " + path, e);
        }
    }

    /**
     * Append one record (creates file + header if missing).
     */
    public static void appendRecord(Path path, LinkedHashMap<String, String> columnToValue) {
        Objects.requireNonNull(columnToValue, "columnToValue");

        WRITE_LOCK.lock();
        try {
            Files.createDirectories(path.getParent());
            boolean newFile = Files.notExists(path);

            CSVFormat format = newFile
                    ? CSVFormat.DEFAULT.builder()
                    .setHeader(columnToValue.keySet().toArray(new String[0]))
                    .get()
                    : writeFormatNoHeader();

            try (BufferedWriter w = Files.newBufferedWriter(
                    path, StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
                 CSVPrinter printer = new CSVPrinter(w, format)) {

                // On new file, CSVPrinter prints header automatically.
                printer.printRecord(columnToValue.values());
            }
        } catch (IOException e) {
            throw new UncheckedIOException("Failed appending CSV: " + path, e);
        } finally {
            WRITE_LOCK.unlock();
        }
    }

    /**
     * Overwrite the entire CSV with rows (always writes header inferred from first row).
     */
    public static void overwrite(Path path, List<LinkedHashMap<String, String>> rows) {
        if (rows == null || rows.isEmpty()) {
            throw new IllegalArgumentException("rows must be non-empty to overwrite");
        }

        WRITE_LOCK.lock();
        try {
            Files.createDirectories(path.getParent());
            String[] headers = rows.get(0).keySet().toArray(new String[0]);

            CSVFormat format = CSVFormat.DEFAULT.builder()
                    .setHeader(headers)
                    .get();

            try (BufferedWriter w = Files.newBufferedWriter(
                    path, StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
                 CSVPrinter printer = new CSVPrinter(w, format)) {

                for (LinkedHashMap<String, String> row : rows) {
                    printer.printRecord(valuesInHeaderOrder(headers, row));
                }
            }
        } catch (IOException e) {
            throw new UncheckedIOException("Failed overwriting CSV: " + path, e);
        } finally {
            WRITE_LOCK.unlock();
        }
    }

    /**
     * Upsert by a key column: update existing row with same key, else append.
     */
    public static void upsert(Path path, String keyColumn, LinkedHashMap<String, String> newRow) {
        Objects.requireNonNull(newRow, "newRow");
        if (!newRow.containsKey(keyColumn)) {
            throw new IllegalArgumentException("newRow must contain keyColumn: " + keyColumn);
        }

        WRITE_LOCK.lock();
        try {
            if (Files.notExists(path)) {
                appendRecord(path, newRow);
                return;
            }

            List<LinkedHashMap<String, String>> rows = readAllAsOrderedMaps(path);
            String keyValue = newRow.get(keyColumn);

            boolean updated = false;
            for (int i = 0; i < rows.size(); i++) {
                LinkedHashMap<String, String> row = rows.get(i);
                if (Objects.equals(row.get(keyColumn), keyValue)) {
                    LinkedHashMap<String, String> merged = new LinkedHashMap<>(row);
                    merged.putAll(newRow); // update/extend columns
                    rows.set(i, merged);
                    updated = true;
                    break;
                }
            }
            if (!updated) rows.add(newRow);

            overwrite(path, rows);
        } finally {
            WRITE_LOCK.unlock();
        }
    }

    // ---------- helpers ----------
    private static List<LinkedHashMap<String, String>> readAllAsOrderedMaps(Path path) {
        try (Reader r = Files.newBufferedReader(path, StandardCharsets.UTF_8);
             CSVParser parser = readFormatWithHeader().parse(r)) {

            List<LinkedHashMap<String, String>> out = new ArrayList<>();
            List<String> headers = new ArrayList<>(parser.getHeaderMap().keySet());

            for (CSVRecord rec : parser) {
                LinkedHashMap<String, String> map = new LinkedHashMap<>();
                for (String h : headers) {
                    map.put(h, rec.get(h));
                }
                out.add(map);
            }
            return out;

        } catch (IOException e) {
            throw new UncheckedIOException("Failed reading CSV: " + path, e);
        }
    }

    private static List<String> valuesInHeaderOrder(String[] headers, LinkedHashMap<String, String> row) {
        List<String> vals = new ArrayList<>(headers.length);
        for (String h : headers) {
            vals.add(row.getOrDefault(h, ""));
        }
        return vals;
    }

    public static void appendUser(String email, String password) {
        LinkedHashMap<String, String> row = new LinkedHashMap<>();
        row.put("email", email);
        row.put("password", password);
        appendRecord(Register_USERS_CSV, row);
    }

    public static void upsertUser(String email, String password) {
        LinkedHashMap<String, String> row = new LinkedHashMap<>();
        row.put("email", email);
        row.put("password", password);
        upsert(Register_USERS_CSV, "email", row);
    }
}
