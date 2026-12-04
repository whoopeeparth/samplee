
import java.net.*;
import java.util.*;

class Prac19Server
{
    static DatagramSocket ds;
    static ArrayList<SocketAddress> clients =
        new ArrayList<>();

    public static void main(String args[]) throws Exception
    {
        ds = new DatagramSocket(8080);

        System.out.println("UDP Chat Server Started...");

        byte data[] = new byte[1024];

        while(true)
        {
            DatagramPacket dp =
                new DatagramPacket(data, data.length);

            ds.receive(dp);

            SocketAddress address = dp.getSocketAddress();

            synchronized(clients)
            {
                if(!clients.contains(address))
                    clients.add(address);
            }

            String msg = new String(
                dp.getData(), 0, dp.getLength());

            System.out.println("Client: " + msg);

            new Thread(() -> {
                try
                {
                    byte send[] = msg.getBytes();

                    synchronized(ds)
                    {
                        synchronized(clients)
                        {
                            for(SocketAddress client : clients)
                            {
                                DatagramPacket reply =
                                    new DatagramPacket(
                                        send, send.length, client);

                                ds.send(reply);
                            }
                        }
                    }
                }
                catch(Exception e)
                {
                    System.out.println(e);
                }
            }).start();
        }
    }
}
