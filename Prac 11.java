import java.security.*;

public class SimpleDSA {
    public static void main(String[] args) throws Exception {

        // Generate DSA Key Pair (Public + Private Key)
        KeyPairGenerator kpg = KeyPairGenerator.getInstance("DSA");
        kpg.initialize(1024);               // key size for DSA
        KeyPair kp = kpg.generateKeyPair();

        PrivateKey privateKey = kp.getPrivate();
        PublicKey publicKey = kp.getPublic();

        String message = "THIS IS DSA SIGNATURE TEST";

        // ------------------ SIGNING ------------------
        Signature dsa = Signature.getInstance("SHA256withDSA");
        dsa.initSign(privateKey);
        dsa.update(message.getBytes());
        byte[] signature = dsa.sign();     // digital signature

        // ------------------ VERIFYING ------------------
        Signature verify = Signature.getInstance("SHA256withDSA");
        verify.initVerify(publicKey);
        verify.update(message.getBytes());
        boolean isValid = verify.verify(signature);

        System.out.println("Message      : " + message);
        System.out.println("Signature    : " + new String(signature));  // raw bytes
        System.out.println("Verified?    : " + isValid);
    }
}