import java.net.*;
import java.io.*;
import java.util.Scanner;

public class TranspositionCipher_client {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("localhost", 5000);
        Scanner sc = new Scanner(System.in);
        DataInputStream in = new DataInputStream(s.getInputStream());
        DataOutputStream out = new DataOutputStream(s.getOutputStream());
        System.out.println("Enter your message:");
        String msg = sc.nextLine();
        System.out.println("enter rows:");
        int row = sc.nextInt();
        System.out.println("enter columns:");
        int col = sc.nextInt();
        out.writeUTF(msg);
        out.writeInt(row);
        out.writeInt(col);
        String encoded_msg = in.readUTF();
        System.out.println("your encoded message is:" + encoded_msg);

    }
}