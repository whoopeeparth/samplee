
import java.net.*;
import java.util.Scanner;

class Prac19Client
{
    public static void main(String args[]) throws Exception
    {
        DatagramSocket ds = new DatagramSocket();

        InetAddress ip = InetAddress.getByName("localhost");

        Scanner sc = new Scanner(System.in);

        Thread receive = new Thread(() -> {
            try
            {
                byte data[] = new byte[1024];

                while(true)
                {
                    DatagramPacket dp =
                        new DatagramPacket(data, data.length);

                    ds.receive(dp);

                    String msg = new String(
                        dp.getData(), 0, dp.getLength());

                    System.out.println("\n" + msg);
                }
            }
            catch(Exception e)
            {
                System.out.println("Disconnected.");
            }
        });

        receive.setDaemon(true);
        receive.start();

        System.out.println("Connected to UDP Chat!");
        System.out.println("Type exit to leave.");

        while(true)
        {
            String msg = sc.nextLine();

            if(msg.equalsIgnoreCase("exit"))
                break;

            byte data[] = msg.getBytes();

            DatagramPacket dp = new DatagramPacket(
                data, data.length, ip, 8080);

            ds.send(dp);
        }

        ds.close();
        sc.close();
    }
}
