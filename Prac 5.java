public class RC4Simple {

    private static byte[] rc4(byte[] key, byte[] data) {
        int[] S = new int[256];
        int j = 0;

        // KSA – Key Scheduling Algorithm
        for (int i = 0; i < 256; i++)
            S[i] = i;

        for (int i = 0; i < 256; i++) {
            j = (j + S[i] + key[i % key.length]) % 256;
            int temp = S[i];
            S[i] = S[j];
            S[j] = temp;
        }

        // PRGA – Pseudo Random Generation Algorithm
        int i = 0;
        j = 0;
        byte[] out = new byte[data.length];

        for (int k = 0; k < data.length; k++) {
            i = (i + 1) % 256;
            j = (j + S[i]) % 256;

            int temp = S[i];
            S[i] = S[j];
            S[j] = temp;

            int t = (S[i] + S[j]) % 256;
            out[k] = (byte)(data[k] ^ S[t]);   // XOR with keystream
        }

        return out;
    }

    public static void main(String[] args) {
        String key = "KEY";
        String plain = "HELLO";

        byte[] encrypted = rc4(key.getBytes(), plain.getBytes());
        byte[] decrypted = rc4(key.getBytes(), encrypted); // RC4 decrypt = encrypt again

        System.out.println("Plain Text  : " + plain);
        System.out.println("Encrypted   : " + new String(encrypted));
        System.out.println("Decrypted   : " + new String(decrypted));
    }
}