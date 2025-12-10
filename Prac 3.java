import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

public class SimpleDES {
    public static void main(String[] args) throws Exception {

        // Generate DES key
        KeyGenerator kg = KeyGenerator.getInstance("DES");
        SecretKey key = kg.generateKey();

        String text = "HELLO";

        // Encrypt
        Cipher c = Cipher.getInstance("DES");
        c.init(Cipher.ENCRYPT_MODE, key);
        byte[] enc = c.doFinal(text.getBytes());

        // Decrypt
        c.init(Cipher.DECRYPT_MODE, key);
        byte[] dec = c.doFinal(enc);

        System.out.println("Original  : " + text);
        System.out.println("Encrypted : " + new String(enc));   // raw bytes
        System.out.println("Decrypted : " + new String(dec));
    }
}