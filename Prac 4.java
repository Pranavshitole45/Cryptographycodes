import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

public class SimpleAES {
    public static void main(String[] args) throws Exception {

        // Generate AES key
        KeyGenerator kg = KeyGenerator.getInstance("AES");
        kg.init(128);                 // AES-128
        SecretKey key = kg.generateKey();

        String text = "HELLO AES";

        // Encrypt
        Cipher c = Cipher.getInstance("AES");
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