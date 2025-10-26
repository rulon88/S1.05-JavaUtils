package wishbox.service;

import java.io.File;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;

public class DirectoryListerService {

    public static void listDirectory(String path) {
        File dir = new File(path);

        if (!dir.exists()) {
            System.err.println(" The specified path does not exist: " + path);
            return;
        }
        if (!dir.isDirectory()) {
            System.err.println(" The specified path is not a directory: " + path);
            return;
        }

        File[] files = dir.listFiles();
        if (files == null || files.length == 0) {
            System.out.println("(Empty directory)");
            return;
        }

        Arrays.sort(files, Comparator.comparing(File::getName, String.CASE_INSENSITIVE_ORDER));

        System.out.println(" Listing directory: " + dir.getAbsolutePath());
        for (File f : files) {
            String type = f.isDirectory() ? "(D)" : "(F)";
            System.out.printf("%s %s [%tc]%n", type, f.getName(), new Date(f.lastModified()));
        }
    }
}
