
package com.careeradvisor.util;

import java.io.InputStream;
import java.io.IOException;
import java.nio.file.*;
import java.util.Objects;

public class DbUtils {
    public static java.nio.file.Path ensureDatabase(String resourceName, String targetDirName) throws IOException {
        java.nio.file.Path userHome = Paths.get(System.getProperty("user.home"));
        java.nio.file.Path appDir = userHome.resolve(targetDirName);
        if (!Files.exists(appDir)) Files.createDirectories(appDir);
        java.nio.file.Path dbPath = appDir.resolve("career_db.sqlite");
        if (Files.exists(dbPath)) return dbPath;
        try (InputStream is = Objects.requireNonNull(DbUtils.class.getResourceAsStream(resourceName))) {
            Files.copy(is, dbPath, StandardCopyOption.REPLACE_EXISTING);
        }
        return dbPath;
    }
}
