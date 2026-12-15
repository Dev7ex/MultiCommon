package com.dev7ex.multicommon.api.util;

import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * Utility class for file operations.
 */
public final class Files {

    private Files() {
    }

    /**
     * Checks if the specified folder contains a file with the given name.
     *
     * @param folder   The folder to search in.
     * @param fileName The name of the file to check for.
     * @return True if the folder contains the file, false otherwise.
     */
    public static boolean containsFile(final File folder, final String fileName) {
        if (!folder.isDirectory()) {
            throw new IllegalArgumentException("Specified file is not a directory: " + folder.getAbsolutePath());
        }

        final File[] files = Objects.requireNonNull(folder.listFiles());

        for (final File file : files) {
            if (file.isFile() && file.getName().equalsIgnoreCase(fileName)) {
                return true;
            }
        }

        return false;
    }

    /**
     * Retrieves a list of files in the specified folder.
     *
     * @param folder The folder to retrieve files from.
     * @return A list of files in the folder.
     * @throws IllegalArgumentException if the specified file is not a directory.
     */
    public static List<File> getFiles(final File folder) {
        if (!folder.isDirectory()) {
            throw new IllegalArgumentException("Specified file is not a directory: " + folder.getAbsolutePath());
        }
        return Arrays.asList(Objects.requireNonNull(folder.listFiles()));
    }

    /**
     * Converts the names of all subdirectories of the specified file to a list of strings.
     *
     * @param file The file containing subdirectories.
     * @return A list of subdirectory names.
     */
    public static List<String> toStringList(final File file) {
        if (!file.isDirectory()) {
            throw new IllegalArgumentException("Specified file is not a directory: " + file.getAbsolutePath());
        }
        return Arrays.stream(Objects.requireNonNull(file.listFiles(File::isDirectory)))
                .map(File::getName)
                .collect(Collectors.toList());
    }

    /**
     * Moves a file to the specified target location.
     * Attempts an atomic move first and falls back to a regular move
     * if atomic moves are not supported by the file system.
     * Replaces the target file if it already exists.
     *
     * @param source The source file to move
     * @param target The target file
     * @throws IOException If an I/O error occurs while moving the file
     * @author MGG
     * @since 22.11.2026
     */
    public static void moveFile(@NotNull final File source, @NotNull final File target) throws IOException {
        try {
            Files.move(source.toPath(), target.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);

        } catch (final AtomicMoveNotSupportedException exception) {
            Files.move(source.toPath(), target.toPath(), StandardCopyOption.REPLACE_EXISTING);
        }
    }

}
