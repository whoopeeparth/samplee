
import java.net.*;
import java.io.*;
import java.util.Scanner;

class Prac10Client
{
    public static void main(String args[]) throws Exception
    {
        Socket s = new Socket("localhost", 8080);

        DataInputStream in = new DataInputStream(s.getInputStream());
        DataOutputStream out = new DataOutputStream(s.getOutputStream());

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Say Hello");
        System.out.println("2. File Transfer");

        System.out.print("Enter choice: ");
        int ch = sc.nextInt();

        out.writeInt(ch);

        if(ch == 1)
        {
            out.writeUTF("Hello Server!");
            out.flush();

            System.out.println("Server: " + in.readUTF());
        }
        else if(ch == 2)
        {
            System.out.print("Enter file name: ");
            String name = sc.next();

            File file = new File(name);
            FileInputStream fin = new FileInputStream(file);

            out.writeLong(file.length());

            byte data[] = new byte[1024];
            int n;

            while((n = fin.read(data)) != -1)
            {
                out.write(data, 0, n);
            }

            out.flush();
            fin.close();

            System.out.println(in.readUTF());
        }

        s.close();
    }
}
