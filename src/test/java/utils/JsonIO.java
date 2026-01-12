package utils;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import java.io.IOException;
import java.io.Reader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;

public class JsonIO {
    static String usersLocation = "./src/test/resources/users.json";

    /**
     * Ensure the JSON file exists and contains a valid JSON array; if not, initialize with "[]".
     */
    private static void ensureArrayFile(String fileLocation) {
        Path path = Paths.get(fileLocation);
        try {
            // Make sure the directory exists
            if (path.getParent() != null) {
                Files.createDirectories(path.getParent());
            }

            // If file doesn't exist or is empty -> write []
            if (Files.notExists(path) || Files.size(path) == 0) {
                Files.writeString(path, "[]", StandardCharsets.UTF_8,
                        StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
                return;
            }

            // If file exists, verify it's a JSON array; if corrupt or not an array -> reset to []
            try (Reader r = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
                Object parsed = new JSONParser().parse(r);
                if (!(parsed instanceof JSONArray)) {
                    Files.writeString(path, "[]", StandardCharsets.UTF_8,
                            StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
                }
            } catch (org.json.simple.parser.ParseException e) {
                Files.writeString(path, "[]", StandardCharsets.UTF_8,
                        StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            }
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to ensure JSON array file at " + fileLocation, e);
        }
    }

    public static void savingUserData(JSONObject jsonObject) {
        try {
            ensureArrayFile(usersLocation);

            // Read existing array
            JSONArray jsonArray;
            try (Reader reader = Files.newBufferedReader(Paths.get(usersLocation), StandardCharsets.UTF_8)) {
                jsonArray = (JSONArray) new JSONParser().parse(reader);
            }

            // Append and write back
            jsonArray.add(jsonObject);
            savingInFile(usersLocation, jsonArray.toJSONString());

        } catch (IOException | org.json.simple.parser.ParseException | ClassCastException e) {
            System.out.println("savingUserData failed: " + e);
        }
    }

    public static void savingInFile(String fileLocation, String content) {
        try {
            Path path = Paths.get(fileLocation);
            if (path.getParent() != null) {
                Files.createDirectories(path.getParent());
            }
            Files.writeString(path, content, StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException e) {
            System.out.println("savingInFile failed: " + e);
        }
    }

    public static String readingUserInformation(int pos, String key) {
        try {
            ensureArrayFile(usersLocation);

            JSONArray arr;
            try (Reader reader = Files.newBufferedReader(Paths.get(usersLocation), StandardCharsets.UTF_8)) {
                arr = (JSONArray) new JSONParser().parse(reader);
            }

            JSONObject obj = (JSONObject) arr.get(pos);
            Object value = (obj != null) ? obj.get(key) : null;
            return (value != null) ? value.toString() : "";
        } catch (IOException | org.json.simple.parser.ParseException
                 | IndexOutOfBoundsException | ClassCastException e) {
            throw new RuntimeException("Failed reading user info (pos=" + pos + ", key=" + key + ")", e);
        }
    }
}
