package wishbox.service;

import java.io.*;
import java.util.Arrays;
import java.util.Comparator;

public class DirectoryTreeToFileService {

    public static void saveTreeToTxt(String dirPath, String outputPath) {
        File root = new File(dirPath);

        if (!root.exists() || !root.isDirectory()) {
            System.err.println(" Invalid directory path: " + dirPath);
            return;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputPath))) {
            writer.write("Directory tree for: " + root.getAbsolutePath());
            writer.newLine();
            writeTree(root, 0, writer);
            System.out.println(" Tree saved to: " + outputPath);
        } catch (IOException e) {
            System.err.println(" Error writing tree: " + e.getMessage());
        }
    }

    private static void writeTree(File dir, int level, BufferedWriter writer) throws IOException {
        File[] files = dir.listFiles();
        if (files == null || files.length == 0) return;

        Arrays.sort(files, Comparator.comparing(File::getName, String.CASE_INSENSITIVE_ORDER));

        for (File f : files) {
            String indent = "  ".repeat(level);
            String type = f.isDirectory() ? "(D)" : "(F)";
            writer.write(indent + type + " " + f.getName());
            writer.newLine();
            if (f.isDirectory()) writeTree(f, level + 1, writer);
        }
    }
}
