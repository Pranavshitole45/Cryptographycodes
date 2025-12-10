public class Caesar {
    public static void main(String[] args) {
        String text = "HELLO";
        int shift = 3;

        String enc = "";
        for(char c : text.toCharArray())
            enc += (char)(c + shift);

        String dec = "";
        for(char c : enc.toCharArray())
            dec += (char)(c - shift);

        System.out.println("Encrypted: " + enc);
        System.out.println("Decrypted: " + dec);
    }
}