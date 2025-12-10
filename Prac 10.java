import java.security.*;

public class SimpleDigitalSignature {
    public static void main(String[] args) throws Exception {

        // Generate RSA Key Pair
        KeyPairGenerator kpg = KeyPairGenerator.getInstance("RSA");
        kpg.initialize(2048);
        KeyPair kp = kpg.generateKeyPair();

        PrivateKey privateKey = kp.getPrivate();
        PublicKey publicKey = kp.getPublic();

        String message = "THIS IS A DIGITAL SIGNATURE TEST";

        // ------------------ SIGNING ------------------
        Signature sign = Signature.getInstance("SHA256withRSA");
        sign.initSign(privateKey);
        sign.update(message.getBytes());
        byte[] signature = sign.sign();

        // ------------------ VERIFYING ------------------
        Signature verify = Signature.getInstance("SHA256withRSA");
        verify.initVerify(publicKey);
        verify.update(message.getBytes());
        boolean valid = verify.verify(signature);

        System.out.println("Original Message : " + message);
        System.out.println("Signature Bytes  : " + new String(signature)); // raw bytes
        System.out.println("Verified?        : " + valid);
    }
}