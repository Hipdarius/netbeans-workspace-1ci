package h19_filesearch;

import java.io.File;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Collections;

/**
 * Classroom search versions returning a list of matching files.
 * MainFrame uses getFilesInFolder.
 */
public class FileUtils {

    // Search using a list of files still to check.
    public static ArrayList<File> getFilesInFolder(File folder, String text, boolean recursive) {

        // Store the files to check and the matching files.
        ArrayList<File> files = new ArrayList<>();
        ArrayList<File> result = new ArrayList<>();

        // Get the files from the current folder.
        File[] folderFiles = folder.listFiles();

        if (folderFiles != null) {
            Collections.addAll(files, folderFiles);
        }

        // Continue until there are no more files to check.
        while (!files.isEmpty()) {

            // Get the first file.
            File file = files.get(0);

            if (file != null) {

                // Add the file if the search text is null or its name matches.
                if (file.isFile() && (text == null || file.getName().contains(text))) {
                    result.add(file);
                }

                // If recursive, add the subfolder's files to the list to check.
                if (recursive && file.isDirectory() && !Files.isSymbolicLink(file.toPath())) {
                    File[] children = file.listFiles();

                    if (children != null) {
                        Collections.addAll(files, children);
                    }
                }
            }

            // Remove the file we have just checked.
            files.removeFirst();
        }

        return result;
    }

    // Alternative classroom version using recursive method calls.
    public static ArrayList<File> getFilesInFolderRecursive(File folder, String text, boolean recursive) {

        // Store the matching files.
        ArrayList<File> result = new ArrayList<>();

        // Get the files from the current folder.
        File[] files = folder.listFiles();

        if (files == null) {
            return result;
        }

        for (int i = 0; i < files.length; i++) {

            // Get the current file.
            File file = files[i];

            // Add the file if the search text is null or its name matches.
            if (file.isFile() && (text == null || file.getName().contains(text))) {
                result.add(file);
            }

            // If recursive and the current file is a directory,
            // add the matches from the recursive call.
            if (recursive && file.isDirectory() && !Files.isSymbolicLink(file.toPath())) {
                result.addAll(getFilesInFolderRecursive(file, text, recursive));
            }
        }

        return result;
    }
}
