package ru.aston.hometask;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public final class StudentLoader {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    private StudentLoader() { }

    public static List<Student> load(String resourceName) throws IOException {
        try (InputStream in = StudentLoader.class.getClassLoader().getResourceAsStream(resourceName)) {
            if (in == null) {
                throw new IOException("Файл не найден в classpath: " + resourceName);
            }
            return MAPPER.readValue(in, new TypeReference<List<Student>>() { });
        }
    }
}