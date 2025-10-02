package com.Hotel.API.utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.charset.StandardCharsets;

public class ResponseUtil {
    private static final ThreadLocal<String> lastResponse = new ThreadLocal<>();

    public static void setLastResponse(String resp) {
        lastResponse.set(resp);
    }

    public static String getLastResponse() {
        return lastResponse.get();
    }

    public static String saveResponseToFile(String testName) {
        try {
            String folder = Paths.get(System.getProperty("user.dir"), "target", "responses").toString();
            Files.createDirectories(Paths.get(folder));
            String fileName = testName + "_" + System.currentTimeMillis() + ".txt";
            Path path = Paths.get(folder, fileName);
            Files.write(path, getLastResponse() == null ? "NO RESPONSE".getBytes() : getLastResponse().getBytes(StandardCharsets.UTF_8));
            return path.toString();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
