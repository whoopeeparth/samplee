import java.net.*;
import java.util.Scanner;

class Prac16dns
{
    public static void main(String args[]) throws Exception
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. URL to IP Address");
        System.out.println("2. IP Address to URL");

        System.out.print("Enter choice: ");
        int ch = sc.nextInt();
        sc.nextLine();

        if(ch == 1)
        {
            System.out.print("Enter URL: ");
            String url = sc.nextLine();

            InetAddress ip = InetAddress.getByName(url);

            System.out.println("IP Address: " +
                ip.getHostAddress());
        }
        else if(ch == 2)
        {
            System.out.print("Enter IP Address: ");
            String address = sc.nextLine();

            InetAddress ip = InetAddress.getByName(address);

            System.out.println("URL/Hostname: " +
                ip.getHostName());
        }
        else
        {
            System.out.println("Invalid choice!");
        }

        sc.close();
    }
}