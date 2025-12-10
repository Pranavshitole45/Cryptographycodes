import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

public class SimpleBlowfish {
    public static void main(String[] args) throws Exception {

        // Generate Blowfish key
        KeyGenerator kg = KeyGenerator.getInstance("Blowfish");
        kg.init(128);                          // 128-bit key
        SecretKey key = kg.generateKey();

        String text = "HELLO BLOWFISH";

        // Encrypt
        Cipher c = Cipher.getInstance("Blowfish");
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