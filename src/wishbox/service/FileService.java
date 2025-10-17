package wishbox.service;

import java.io.*;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;

public class FileService {


    public static void readTxtFile(String path) {
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            System.out.println("📖 " + path);
            while ((line = br.readLine()) != null) System.out.println(line);
        } catch (IOException e) {
            System.err.println("  Error reading: " + e.getMessage());
        }
    }


    public static void saveTreeToTxt(File root, String outputPath) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(outputPath))) {
            writeTreeRecursive(root, 0, bw);
            System.out.println(" Tree saved to: " + outputPath);
        } catch (IOException e) {
            System.err.println(" Error writing tree: " + e.getMessage());
        }
    }

    public static void printTree(File dir) {
        File[] files = dir.listFiles();
        if (files == null) return;
        Arrays.sort(files);
        for (File f : files) {
            String type = f.isDirectory() ? "(D)" : "(F)";
            System.out.printf("%s %s [%tc]%n", type, f.getName(), new Date(f.lastModified()));
            if (f.isDirectory()) printTree(f);
        }
    }

    private static final DateTimeFormatter FMT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").withZone(ZoneId.systemDefault());

    private static void writeTreeRecursive(File dir, int level, Writer out) throws IOException {
        if (dir == null || !dir.exists()) return;
        File[] files = dir.listFiles();
        if (files == null) return;

        Arrays.sort(files, Comparator.comparing(File::getName, String.CASE_INSENSITIVE_ORDER));
        String indent = "  ".repeat(Math.max(0, level));

        for (File f : files) {
            String type = f.isDirectory() ? "(D)" : "(F)";
            String date = FMT.format(Instant.ofEpochMilli(f.lastModified()));
            out.write(indent + type + " " + f.getName() + " [" + date + "]\n");
            if (f.isDirectory()) writeTreeRecursive(f, level + 1, out);
        }
        out.flush();
    }
}
