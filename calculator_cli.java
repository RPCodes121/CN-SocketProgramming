import java.net.*;
import java.io.*;
import java.util.Scanner;

public class calculator_cli {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("localhost", 5000);
        Scanner sc = new Scanner(System.in);
        DataInputStream in = new DataInputStream(s.getInputStream());
        DataOutputStream out = new DataOutputStream(s.getOutputStream());
        System.out.println(in.readUTF());
        System.out.println(in.readUTF());
        int choice = sc.nextInt();
        out.writeInt(choice);
        if (choice == 5) {
            s.close();
            return;
        }
        System.out.println(in.readUTF());
        int num1 = sc.nextInt();
        out.writeInt(num1);
        System.out.println(in.readUTF());
        int num2 = sc.nextInt();
        out.writeInt(num2);
        int result = in.readInt();
        System.out.println("result:" + result);
        s.close();
    }

}
