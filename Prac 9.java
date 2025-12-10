import java.security.*;
import javax.crypto.Cipher;

public class SimpleRSA {
    public static void main(String[] args) throws Exception {

        // Generate RSA key pair (public & private key)
        KeyPairGenerator kpg = KeyPairGenerator.getInstance("RSA");
        kpg.initialize(2048);                 // key size
        KeyPair kp = kpg.generateKeyPair();

        PublicKey pubKey = kp.getPublic();
        PrivateKey privKey = kp.getPrivate();

        String text = "HELLO RSA";

        // Encrypt using PUBLIC key
        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(Cipher.ENCRYPT_MODE, pubKey);
        byte[] encrypted = cipher.doFinal(text.getBytes());

        // Decrypt using PRIVATE key
        cipher.init(Cipher.DECRYPT_MODE, privKey);
        byte[] decrypted = cipher.doFinal(encrypted);

        System.out.println("Original  : " + text);
        System.out.println("Encrypted : " + new String(encrypted));   // raw bytes
        System.out.println("Decrypted : " + new String(decrypted));
    }
}