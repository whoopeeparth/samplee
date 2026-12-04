
import java.net.*;
import java.io.*;
import java.util.*;

class Prac18Server
{
    static ArrayList<PrintWriter> clients = new ArrayList<>();

    public static void main(String args[]) throws Exception
    {
        ServerSocket ss = new ServerSocket(8080);

        System.out.println("Chat Server Started...");

        while(true)
        {
            Socket s = ss.accept();
            System.out.println("Client Connected!");

            PrintWriter out = new PrintWriter(
                s.getOutputStream(), true);

            synchronized(clients)
            {
                clients.add(out);
            }

            new Thread(() -> {
                try
                {
                    BufferedReader in = new BufferedReader(
                        new InputStreamReader(s.getInputStream()));

                    String msg;

                    while((msg = in.readLine()) != null)
                    {
                        System.out.println("Client: " + msg);

                        synchronized(clients)
                        {
                            for(PrintWriter p : clients)
                            {
                                p.println(msg);
                            }
                        }
                    }
                }
                catch(Exception e)
                {
                    System.out.println("Client disconnected.");
                }
                finally
                {
                    synchronized(clients)
                    {
                        clients.remove(out);
                    }

                    try
                    {
                        s.close();
                    }
                    catch(Exception e) {}
                }
            }).start();
        }
    }
}
