package wishbox.service;

import java.io.*;

public class TextFileReaderService {

    public static void readTxtFile(String filePath) {
        File file = new File(filePath);

        if (!file.exists() || !file.isFile()) {
            System.err.println(" File not found: " + filePath);
            return;
        }

        System.out.println(" Reading file: " + file.getName());
        System.out.println("----------------------------------");

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.err.println(" Error reading file: " + e.getMessage());
        }

        System.out.println("----------------------------------");
    }
}
