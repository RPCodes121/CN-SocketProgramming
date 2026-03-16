import java.net.*;
import java.io.*;

public class calculator_server {
    public static int calculate(int num1, int num2, int choice) {
        switch (choice) {
            case 1:
                return num1 + num2;
            case 2:
                return num1 - num2;
            case 3:
                return num1 * num2;
            case 4:
                return num1 / num2;
            default:
                return num1 / 0;
        }
    }

    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(5000);
        Socket s = ss.accept();
        DataInputStream in = new DataInputStream(s.getInputStream());
        DataOutputStream out = new DataOutputStream(s.getOutputStream());
        while (true) {
            out.writeUTF("welcome to calculator");
            out.writeUTF("1.Addition 2.Subtraction 3.Multiplication 4.Division 5.exit");
            int choice = in.readInt();
            if (choice == 5) {
                break;
            }
            out.writeUTF("enter 1st number:");
            int num1 = in.readInt();
            out.writeUTF("enter 2nd number:");
            int num2 = in.readInt();
            int result = calculate(num1, num2, choice);
            out.writeInt(result);

        }
        ss.close();
        s.close();
    }
}
