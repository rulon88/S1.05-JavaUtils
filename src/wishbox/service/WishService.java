package wishbox.service;

import wishbox.model.Wish;
import wishbox.model.WishList;
import wishbox.utils.ConfigLoader;
import wishbox.utils.Encryptor;

import javax.crypto.SecretKey;
import java.io.File;
import java.util.*;
import java.util.Comparator;

public class WishService {
    private final ConfigLoader config;
    private final Scanner sc = new Scanner(System.in);
    private final File dataDir;
    private final SerializerService serializer = new SerializerService();

    public WishService(ConfigLoader config) {
        this.config = config;
        this.dataDir = new File(config.get("data.directory"));
        if (!dataDir.exists()) dataDir.mkdirs();
    }

    public void createWishList() {
        System.out.println("""
                Hi there 🌷 Let's create your personal wish list.
                For inspiration:
                 → "Meeting under the stars at the Mallorca Observatory, where total darkness reveals your light."
                """);

        System.out.print("Give your list a name: ");
        String listName = sc.nextLine().trim().replace(" ", "_");
        WishList list = new WishList(listName);

        int count = readIntInRange("How many wishes (3–10)? ", 3, 10);
        for (int i = 1; i <= count; i++) {
            System.out.print(i + ": ");
            list.addWish(new Wish(sc.nextLine()));
        }

        String txtPath = dataDir.getPath() + File.separator + listName + ".txt";
        FileService.saveTreeToTxt(new File(txtPath).getParentFile(), dataDir.getPath() + File.separator + "_tmp.txt");
        SimpleTxtWriter.saveListPretty(list, txtPath);

        String serPath = config.get("records.file");
        serializer.serializeWishList(list, serPath);

        System.out.println(" List saved to: " + txtPath);
        pauseReturnToMenu();
    }

    public void viewWishLists() {
        System.out.println(" Lists in your vault (" + dataDir.getPath() + "):");
        File[] files = dataDir.listFiles((dir, name) -> name.endsWith(".txt"));
        if (files == null || files.length == 0) {
            System.out.println("(empty)");
            pauseReturnToMenu();
            return;
        }
        Arrays.sort(files, Comparator.comparing(File::getName, String.CASE_INSENSITIVE_ORDER));
        for (File f : files) System.out.println(" - " + f.getName());
        pauseReturnToMenu();
    }

    public void readWishList() {
        System.out.println("\n Available wish lists:");
        viewWishLists();
        System.out.print("\nEnter list name to read (without extension): ");
        String name = sc.nextLine().trim();
        if (!name.endsWith(".txt")) name += ".txt";
        File file = new File(dataDir, name);
        if (!fileExists(file)) return;
        FileService.readTxtFile(file.getPath());
        pauseReturnToMenu();
    }

    public void deleteWishList() {
        System.out.print("Enter list name to delete (e.g., My_List.txt): ");
        String name = sc.nextLine().trim();
        File file = new File(dataDir, name);
        if (!fileExists(file)) return;
        if (confirm("Are you sure you want to delete this file?")) {
            if (file.delete()) System.out.println(" Deleted.");
            else System.out.println(" Could not delete.");
        }
        pauseReturnToMenu();
    }

    public void printDirectoryTree() {
        System.out.println("\nDirectory tree of your vault:\n");
        FileService.printTree(dataDir);
        System.out.println("\nEnd of tree.\n");
        pauseReturnToMenu();
    }

    public void saveDirectoryTreeToTxt() {
        String outPath = config.get("log.file");
        FileService.saveTreeToTxt(dataDir, outPath);
        System.out.println(" Tree saved to: " + outPath);
        pauseReturnToMenu();
    }

    public void serializeDemo() {
        String serPath = config.get("records.file");
        WishList demo = new WishList("Demo_List");
        demo.addWish(new Wish("Be kind to myself"));
        demo.addWish(new Wish("Learn something new"));
        serializer.serializeWishList(demo, serPath);
        WishList loaded = serializer.deserializeWishList(serPath);
        if (loaded != null) System.out.println(loaded);
        pauseReturnToMenu();
    }

    public void encryptOrDecrypt() {
        System.out.println("\n1) Encrypt a file");
        System.out.println("2) Decrypt a file");
        System.out.print("Choose an option: ");
        int option = Integer.parseInt(sc.nextLine());
        System.out.print("Enter file name (without extension): ");
        String name = sc.nextLine().trim();

        switch (option) {
            case 1 -> encryptFile(name);
            case 2 -> decryptFile(name);
            default -> System.out.println("Invalid option.");
        }
        pauseReturnToMenu();
    }

    private void encryptFile(String name) {
        File input = new File(dataDir, name + ".txt");
        File output = new File(dataDir, name + ".enc");
        processCrypto(input, output, true);
    }

    private void decryptFile(String name) {
        File input = new File(dataDir, name + ".enc");
        File output = new File(dataDir, name + "_dec.txt");
        processCrypto(input, output, false);
    }

    private void processCrypto(File input, File output, boolean encrypt) {
        if (!fileExists(input)) return;
        try {
            System.out.print("Enter your password: ");
            String password = sc.nextLine().trim();
            SecretKey key = Encryptor.deriveKeyFromPassword(password);
            if (encrypt) {
                Encryptor.encryptFile(input, output, key);
                System.out.println("Encrypted: " + output.getName());
            } else {
                Encryptor.decryptFile(input, output, key);
                System.out.println("Decrypted: " + output.getName());
            }
        } catch (Exception e) {
            System.err.println("Encryption error: " + e.getMessage());
        }
    }

    private static class SimpleTxtWriter {
        static void saveListPretty(WishList list, String path) {
            try (java.io.BufferedWriter bw = new java.io.BufferedWriter(new java.io.FileWriter(path))) {
                bw.write(list.toString());
            } catch (java.io.IOException e) {
                System.err.println(" Error writing list: " + e.getMessage());
            }
        }
    }

    private int readIntInRange(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String raw = sc.nextLine().trim();
            try {
                int n = Integer.parseInt(raw);
                if (n >= min && n <= max) return n;
            } catch (NumberFormatException ignored) {}
            System.out.println("Please enter a number between " + min + " and " + max + ".");
        }
    }

    private boolean fileExists(File f) {
        if (!f.exists()) {
            System.out.println(" File not found: " + f.getName());
            pauseReturnToMenu();
            return false;
        }
        return true;
    }

    private boolean confirm(String msg) {
        System.out.print(msg + " (Y/N): ");
        return sc.nextLine().trim().equalsIgnoreCase("Y");
    }

    private void pauseReturnToMenu() {
        System.out.println("\nPress Enter to return to the menu...");
        sc.nextLine();
    }
}
