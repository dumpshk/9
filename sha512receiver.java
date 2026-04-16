import java.io.*;
import java.net.*;

public class ClientSHA {
    public static void main(String[] args) throws Exception {

        Socket s = new Socket("localhost", 9000);
        DataInputStream in = new DataInputStream(s.getInputStream());

        String message = in.readUTF();
        String receivedHash = in.readUTF();

        System.out.println("Received Message: " + message);
        System.out.println("Received Hash:\n" + receivedHash);

        String computedHash = simpleSHA512(message);

        System.out.println("\nComputed Hash:\n" + computedHash);

        if (receivedHash.equals(computedHash)) {
            System.out.println("Integrity Verified");
        } else {
            System.out.println("Message Tampered");
        }

        in.close();
        s.close();
    }

    // Same hash function
    public static String simpleSHA512(String msg) {

        long[] H = {
            0x6a09e667f3bcc908L, 0xbb67ae8584caa73bL,
            0x3c6ef372fe94f82bL, 0xa54ff53a5f1d36f1L,
            0x510e527fade682d1L, 0x9b05688c2b3e6c1fL,
            0x1f83d9abfb41bd6bL, 0x5be0cd19137e2179L
        };

        for (char c : msg.toCharArray()) {
            for (int i = 0; i < H.length; i++) {
                H[i] ^= (c << (i % 8));
                H[i] = (H[i] << 1) | (H[i] >>> 63);
            }
        }

        StringBuilder hex = new StringBuilder();
        for (long h : H) {
            hex.append(String.format("%016x", h));
        }

        return hex.toString();
    }
}
