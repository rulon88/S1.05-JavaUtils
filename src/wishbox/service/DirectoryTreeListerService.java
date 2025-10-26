package wishbox.service;

import java.io.File;
import java.util.Arrays;
import java.util.Comparator;

public class DirectoryTreeListerService {

    public static void listTree(String path) {
        File root = new File(path);

        if (!root.exists()) {
            System.err.println(" The specified path does not exist: " + path);
            return;
        }
        if (!root.isDirectory()) {
            System.err.println(" The specified path is not a directory: " + path);
            return;
        }

        System.out.println(" Directory tree for: " + root.getAbsolutePath());
        printTree(root, 0);
    }

    private static void printTree(File dir, int level) {
        File[] files = dir.listFiles();
        if (files == null || files.length == 0) return;

        Arrays.sort(files, Comparator.comparing(File::getName, String.CASE_INSENSITIVE_ORDER));

        for (File f : files) {
            String indent = "  ".repeat(level);
            String type = f.isDirectory() ? "(D)" : "(F)";
            System.out.println(indent + type + " " + f.getName());
            if (f.isDirectory()) {
                printTree(f, level + 1);
            }
        }
    }
}
