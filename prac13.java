import java.net.*;
import java.io.*;
import java.util.Scanner;

class Prac13
{
    public static void main(String args[]) throws Exception
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Send File");
        System.out.println("2. Receive File");
        System.out.print("Enter choice: ");
        int ch = sc.nextInt();
        sc.nextLine();

        DatagramSocket ds = new DatagramSocket(5000);

        if(ch == 1)
        {
            System.out.print("Enter receiver IP: ");
            String ip = sc.nextLine();

            System.out.println("1. Script");
            System.out.println("2. Text");
            System.out.println("3. Audio");
            System.out.println("4. Video");
            System.out.print("Enter file type: ");
            int type = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter file name: ");
            String name = sc.nextLine();

            File file = new File(name);
            FileInputStream fin = new FileInputStream(file);

            InetAddress address = InetAddress.getByName(ip);

            byte data[] = new byte[1024];
            int n;

            while((n = fin.read(data)) != -1)
            {
                DatagramPacket dp = new DatagramPacket(
                    data, n, address, 5000);

                ds.send(dp);
            }

            byte end[] = "END".getBytes();

            DatagramPacket dp = new DatagramPacket(
                end, end.length, address, 5000);

            ds.send(dp);

            fin.close();

            System.out.println("File sent successfully!");
        }
        else if(ch == 2)
        {
            System.out.println("Waiting to receive file...");

            System.out.print("Enter output file name: ");
            String name = sc.nextLine();

            FileOutputStream fout = new FileOutputStream(name);

            byte data[] = new byte[1024];

            while(true)
            {
                DatagramPacket dp = new DatagramPacket(
                    data, data.length);

                ds.receive(dp);

                String msg = new String(
                    dp.getData(), 0, dp.getLength());

                if(msg.equals("END"))
                    break;

                fout.write(dp.getData(), 0, dp.getLength());
            }

            fout.close();

            System.out.println("File received successfully!");
        }

        ds.close();
    }
}