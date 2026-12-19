package ru.aston.hometask;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public class StudentLoader {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    public static List<Student> load(String resourceName) throws IOException {
        try (InputStream in = StudentLoader.class.getClassLoader().getResourceAsStream(resourceName)) {
            if (in == null) {
                throw new IOException("Файл не найден: " + resourceName);
            }
            return MAPPER.readValue(in, new TypeReference<List<Student>>() { });
        }
    }
}