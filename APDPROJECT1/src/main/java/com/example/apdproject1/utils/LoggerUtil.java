package com.example.apdproject1.utils;

import java.io.IOException;
import java.util.logging.*;

public class LoggerUtil {
    public static final Logger logger = Logger.getLogger("HotelLogger");

    // LoggerUtil.java
    static {
        try {
            java.nio.file.Files.createDirectories(java.nio.file.Paths.get("logs")); // Ensure logs dir exists
            FileHandler fileHandler = new FileHandler("logs/system_logs.%g.log", 1024 * 1024, 10, true);
            fileHandler.setFormatter(new SimpleFormatter());
            logger.addHandler(fileHandler);
            logger.setLevel(Level.ALL);
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Failed to initialize logger", e);
        }
    }

}
