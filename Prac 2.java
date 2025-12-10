public class PlayfairSimple {
    public static void main(String[] args) {

        String text = "HELLO";
        text = text.replace("J", "I").replaceAll(" ", "");

        String key = "PLAYFIREXMBCDGHKNOQSTUVWZ"; // simple 25-letter matrix

        String enc = "";
        String dec = "";

        // Encryption (shift +1)
        for(char c : text.toCharArray()) {
            int i = key.indexOf(c);
            enc += key.charAt((i + 1) % 25);
        }

        // Decryption (shift -1)
        for(char c : enc.toCharArray()) {
            int i = key.indexOf(c);
            dec += key.charAt((i - 1 + 25) % 25);
        }

        System.out.println("Original : " + text);
        System.out.println("Encrypted: " + enc);
        System.out.println("Decrypted: " + dec);
    }
}