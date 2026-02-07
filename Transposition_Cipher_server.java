import java.net.*;
import java.io.*;

public class Transposition_Cipher_server {
    public static String transposition(String msg, int rows, int col) {
        msg = msg.replaceAll("\\s+", " ");
        char[][] matrix = new char[rows][col];
        int k = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < col; j++) {
                if (k < msg.length()) {
                    matrix[i][j] = msg.charAt(k++);
                } else {
                    matrix[i][j] = 'X';
                }
            }
        }

        StringBuilder ciphermessage = new StringBuilder();
        for (int i = 0; i < col; i++) {
            for (int j = 0; j < rows; j++) {
                ciphermessage.append(matrix[i][j]);
            }
        }
        return ciphermessage.toString();

    }

    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(5000);
        Socket s = ss.accept();
        DataInputStream in = new DataInputStream(s.getInputStream());
        DataOutputStream out = new DataOutputStream(s.getOutputStream());
        String msg = in.readUTF();
        int rows = in.readInt();
        int col = in.readInt();

        String encrypted = transposition(msg, rows, col);
        out.writeUTF(encrypted);
    }
}
