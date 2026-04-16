
import java.io.*;
import java.net.*;

public class ServerSHA {
    public static void main(String[] args) throws Exception {

        ServerSocket ss = new ServerSocket(9000);
        System.out.println("Waiting for Receiver...");
        Socket s = ss.accept();

        DataOutputStream out = new DataOutputStream(s.getOutputStream());
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter Message: ");
        String message = br.readLine();

        String hash = simpleSHA512(message);

        System.out.println("Original Message: " + message);
        System.out.println("Generated Hash:\n" + hash);

        out.writeUTF(message);
        out.writeUTF(hash);

        out.close();
        s.close();
        ss.close();
    }

    // Simplified SHA-512-like function
    public static String simpleSHA512(String msg) {

        long[] H = {
            0x6a09e667f3bcc908L, 0xbb67ae8584caa73bL,
            0x3c6ef372fe94f82bL, 0xa54ff53a5f1d36f1L,
            0x510e527fade682d1L, 0x9b05688c2b3e6c1fL,
            0x1f83d9abfb41bd6bL, 0x5be0cd19137e2179L
        };

        for (char c : msg.toCharArray()) {
            for (int i = 0; i < H.length; i++) {
                H[i] ^= (c << (i % 8));         // XOR mixing
                H[i] = (H[i] << 1) | (H[i] >>> 63); // rotate
            }
        }

        StringBuilder hex = new StringBuilder();
        for (long h : H) {
            hex.append(String.format("%016x", h));
        }

        return hex.toString(); // 128 hex chars (512-bit)
    }
}

