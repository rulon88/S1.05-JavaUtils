package wishbox.utils;

import javax.crypto.*;
import javax.crypto.spec.IvParameterSpec;
import java.io.*;
import java.security.SecureRandom;

public class Encryptor {

    private static final String TRANSFORMATION = "AES/CBC/PKCS5Padding";
    private static final int IV_SIZE = 16;

    public static SecretKey generateKey() throws Exception {
        KeyGenerator keyGen = KeyGenerator.getInstance("AES");
        keyGen.init(128);
        return keyGen.generateKey();
    }

    public static void encryptFile(File inputFile, File outputFile, SecretKey key) throws Exception {
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        byte[] iv = new byte[IV_SIZE];
        new SecureRandom().nextBytes(iv);
        cipher.init(Cipher.ENCRYPT_MODE, key, new IvParameterSpec(iv));
        byte[] inputBytes = readAllBytes(inputFile);
        byte[] encryptedBytes = cipher.doFinal(inputBytes);
        try (FileOutputStream out = new FileOutputStream(outputFile)) {
            out.write(iv);
            out.write(encryptedBytes);
        }
    }

    public static void decryptFile(File inputFile, File outputFile, SecretKey key) throws Exception {
        byte[] fileContent = readAllBytes(inputFile);
        byte[] iv = new byte[IV_SIZE];
        System.arraycopy(fileContent, 0, iv, 0, IV_SIZE);
        byte[] encryptedData = new byte[fileContent.length - IV_SIZE];
        System.arraycopy(fileContent, IV_SIZE, encryptedData, 0, encryptedData.length);
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(Cipher.DECRYPT_MODE, key, new IvParameterSpec(iv));
        byte[] decryptedBytes = cipher.doFinal(encryptedData);
        try (FileOutputStream out = new FileOutputStream(outputFile)) {
            out.write(decryptedBytes);
        }
    }

    private static byte[] readAllBytes(File file) throws IOException {
        try (FileInputStream fis = new FileInputStream(file)) {
            return fis.readAllBytes();
        }
    }

    public static SecretKey deriveKeyFromPassword(String password) throws Exception {
        byte[] keyBytes = new byte[16];
        byte[] passwordBytes = password.getBytes("UTF-8");
        System.arraycopy(passwordBytes, 0, keyBytes, 0, Math.min(passwordBytes.length, keyBytes.length));
        return new javax.crypto.spec.SecretKeySpec(keyBytes, "AES");
    }
}
