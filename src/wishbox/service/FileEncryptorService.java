package wishbox.service;

import wishbox.utils.Encryptor;
import javax.crypto.SecretKey;
import java.io.File;
import java.util.Scanner;

public class FileEncryptorService {

    private static final Scanner sc = new Scanner(System.in);

    public static void processFile(boolean encrypt, File dataDir) {
        System.out.print("Enter file name (without extension): ");
        String name = sc.nextLine().trim();

        File input;
        File output;

        if (encrypt) {
            input = new File(dataDir, name + ".txt");
            output = new File(dataDir, name + ".enc");
        } else {
            input = new File(dataDir, name + ".enc");
            output = new File(dataDir, name + "_dec.txt");
        }

        if (!input.exists()) {
            System.err.println(" File not found: " + input.getName());
            return;
        }

        System.out.print("Enter your password: ");
        String password = sc.nextLine().trim();
        System.out.print("Choose mode (ECB/CBC): ");
        String mode = sc.nextLine().trim().toUpperCase();

        try {
            SecretKey key = Encryptor.deriveKeyFromPassword(password);
            if (encrypt) {
                Encryptor.encryptFile(input, output, key, mode);
                System.out.println("Encrypted: " + output.getName());
            } else {
                Encryptor.decryptFile(input, output, key, mode);
                System.out.println("Decrypted: " + output.getName());
            }
        } catch (Exception e) {
            System.err.println("Encryption error: " + e.getMessage());
        }
    }
}
