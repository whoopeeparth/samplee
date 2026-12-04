
import java.io.*;
import java.net.*;
import java.util.Scanner;

class Prac18Client
{
    public static void main(String args[]) throws Exception
    {
        Socket s = new Socket("localhost", 8080);

        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));

        PrintWriter out = new PrintWriter(
            s.getOutputStream(), true);

        Scanner sc = new Scanner(System.in);

        Thread receive = new Thread(() -> {
            try
            {
                String msg;

                while((msg = in.readLine()) != null)
                {
                    System.out.println("\n" + msg);
                }
            }
            catch(Exception e)
            {
                System.out.println("Disconnected from server.");
            }
        });

        receive.setDaemon(true);
        receive.start();

        System.out.println("Connected to Chat Server!");
        System.out.println("Type exit to leave chat.");

        while(true)
        {
            String msg = sc.nextLine();

            if(msg.equalsIgnoreCase("exit"))
                break;

            out.println(msg);
        }

        s.close();
        sc.close();
    }
}
