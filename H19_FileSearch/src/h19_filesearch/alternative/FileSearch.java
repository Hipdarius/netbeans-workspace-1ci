package h19_filesearch.alternative;

import java.io.File;
import java.nio.file.Files;

/**
 * Original String-based search kept as an alternative.
 * MainFrame uses FileUtils.
 */
public class FileSearch {

    public String search(File directory, String text, boolean recursive) {
        if (!directory.isDirectory()) {
            return "Choose an existing directory.";
        }

        if (text.isEmpty()) {
            return "Enter part of a file name in the second box.";
        }

        StringBuilder result = new StringBuilder();
        searchDirectory(directory, text, recursive, result);

        if (result.length() == 0) {
            return "No matching files.";
        }

        return result.toString();
    }

    private void searchDirectory(File directory, String text, boolean recursive, StringBuilder result) {
        File[] files = directory.listFiles();

        if (files == null) {
            result.append("Could not open ").append(directory).append('\n');
            return;
        }

        for (File file : files) {
            if (file.isFile() && file.getName().contains(text)) {
                result.append(file.getAbsolutePath()).append('\n');
            } else if (recursive && file.isDirectory() && !Files.isSymbolicLink(file.toPath())) {
                searchDirectory(file, text, true, result);
            }
        }
    }
}
