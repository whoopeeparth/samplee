import java.io.*;
import java.net.*;
import java.util.Scanner;

class Prac12Client
{
    public static void main(String args[]) throws Exception
    {
        Socket s = new Socket("localhost", 8080);

        DataInputStream in =
            new DataInputStream(s.getInputStream());

        DataOutputStream out =
            new DataOutputStream(s.getOutputStream());

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Audio File Transfer");
        System.out.println("2. Video File Transfer");

        System.out.print("Enter choice: ");
        int ch = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter file name with path: ");
        String path = sc.nextLine();

        File file = new File(path);
        FileInputStream fin = new FileInputStream(file);

        out.writeInt(ch);
        out.writeUTF(file.getName());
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

        s.close();
    }
}