package practicals;
import java.io.FileInputStream;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.Scanner;

public class FileIntegrityChecker {

    // Method to convert byte array to Hex string
    private static String bytesToHex(byte[] hash) {
        StringBuilder hexString = new StringBuilder();
        for (byte b : hash) {
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) hexString.append('0');
            hexString.append(hex);
        }
        return hexString.toString();
    }

    // Method to compute hash for the file
    private static String computeHash(String filePath, String algorithm) {
        try {
            MessageDigest digest = MessageDigest.getInstance(algorithm);
            InputStream fis = new FileInputStream(filePath);

            byte[] buffer = new byte[1024];
            int bytesRead;

            while ((bytesRead = fis.read(buffer)) != -1) {
                digest.update(buffer, 0, bytesRead);
            }
            fis.close();

            return bytesToHex(digest.digest());
        } catch (Exception e) {
            System.out.println("Error computing " + algorithm + " hash: " + e.getMessage());
            return null;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter file path:");
        String filePath = sc.nextLine();

        // Calculate MD5 and SHA-1 hash values
        String md5Hash = computeHash(filePath, "MD5");
        String sha1Hash = computeHash(filePath, "SHA-1");

        // Display results
        System.out.println("\n===== File Integrity Hash Values =====");
        System.out.println("MD5 Hash   : " + md5Hash);
        System.out.println("SHA-1 Hash : " + sha1Hash);
    }
}