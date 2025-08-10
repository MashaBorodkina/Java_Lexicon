package se.lexicon.mb.OOP.TODO;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.nio.file.Files;
import java.nio.file.Path;

public class JsonUtil {
    private static final ObjectMapper MAPPER = new ObjectMapper()
            .registerModule(new JavaTimeModule()) // LocalDate
            .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS)
            .enable(SerializationFeature.INDENT_OUTPUT); // красивый JSON

    private JsonUtil() {}

    public static String toJson(Object value) {
        try { return MAPPER.writeValueAsString(value); }
        catch (Exception e) { throw new RuntimeException("Serialize error", e); }
    }

    public static <T> T fromJson(String json, Class<T> type) {
        try { return MAPPER.readValue(json, type); }
        catch (Exception e) { throw new RuntimeException("Deserialize error", e); }
    }

    public static <T> T fromJson(String json, TypeReference<T> typeRef) {
        try { return MAPPER.readValue(json, typeRef); }
        catch (Exception e) { throw new RuntimeException("Deserialize error", e); }
    }

    public static void writeToFile(Object value, Path path) {
        try {
            if (path.getParent() != null) Files.createDirectories(path.getParent());
            Files.writeString(path, toJson(value));
        } catch (Exception e) { throw new RuntimeException("Write file error: " + path, e); }
    }

    public static <T> T readFromFile(Path path, Class<T> type) {
        try { return fromJson(Files.readString(path), type); }
        catch (Exception e) { throw new RuntimeException("Read file error: " + path, e); }
    }

    public static <T> T readFromFile(Path path, TypeReference<T> typeRef) {
        try { return fromJson(Files.readString(path), typeRef); }
        catch (Exception e) { throw new RuntimeException("Read file error: " + path, e); }
    }
}
