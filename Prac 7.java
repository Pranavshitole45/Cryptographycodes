import java.security.MessageDigest;

public class SimpleSHA256 {
    public static void main(String[] args) throws Exception {

        String text = "HELLO SHA256";

        // Create SHA-256 MessageDigest object
        MessageDigest md = MessageDigest.getInstance("SHA-256");

        // Convert text to hash bytes
        byte[] hash = md.digest(text.getBytes());

        // Convert bytes to hexadecimal string
        StringBuilder hex = new StringBuilder();
        for (byte b : hash) {
            hex.append(String.format("%02x", b));
        }

        System.out.println("Input Text : " + text);
        System.out.println("SHA-256 Hash : " + hex.toString());
    }
}