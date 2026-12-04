
import java.net.*;
import java.io.*;

class Prac11Server
{
    public static void main(String args[]) throws Exception
    {
        ServerSocket ss = new ServerSocket(8080);
        System.out.println("Waiting for client...");

        Socket s = ss.accept();
        System.out.println("Client connected!");

        DataInputStream in = new DataInputStream(s.getInputStream());
        DataOutputStream out = new DataOutputStream(s.getOutputStream());

        int type = in.readInt();
        int ch = in.readInt();

        double a = in.readDouble();
        double ans = 0;

        if(type == 1)
        {
            double b = in.readDouble();

            if(ch == 1)
                ans = a + b;
            else if(ch == 2)
                ans = a - b;
            else if(ch == 3)
                ans = a * b;
            else if(ch == 4 && b != 0)
                ans = a / b;

            if(ch == 4 && b == 0)
                out.writeUTF("Division by zero!");
            else
                out.writeUTF("Result = " + ans);
        }
        else if(type == 2)
        {
            double rad = Math.toRadians(a);

            if(ch == 1)
                ans = Math.sin(rad);
            else if(ch == 2)
                ans = Math.cos(rad);
            else if(ch == 3)
                ans = Math.tan(rad);

            if(ch == 3 && Math.abs(Math.cos(rad)) < 0.000001)
                out.writeUTF("Tangent is undefined!");
            else
                out.writeUTF("Result = " + ans);
        }

        out.flush();

        s.close();
        ss.close();
    }
}
