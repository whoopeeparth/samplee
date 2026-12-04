
import java.net.*;
import java.io.*;

class Prac10Server
{
    public static void main(String args[]) throws Exception
    {
        ServerSocket ss = new ServerSocket(8080);
        System.out.println("Waiting for client...");

        Socket s = ss.accept();
        System.out.println("Client connected!");

        DataInputStream in = new DataInputStream(s.getInputStream());
        DataOutputStream out = new DataOutputStream(s.getOutputStream());

        int ch = in.readInt();

        if(ch == 1)
        {
            String msg = in.readUTF();
            System.out.println("Client: " + msg);

            out.writeUTF("Hello Client!");
            out.flush();
        }
        else if(ch == 2)
        {
            long size = in.readLong();

            FileOutputStream file =
                new FileOutputStream("received.txt");

            byte data[] = new byte[1024];

            while(size > 0)
            {
                int n = (int)Math.min(data.length, size);
                in.readFully(data, 0, n);
                file.write(data, 0, n);
                size = size - n;
            }

            file.close();
            System.out.println("File received successfully!");
            out.writeUTF("File received successfully!");
            out.flush();
        }

        s.close();
        ss.close();
    }
}
