
import java.net.*;
import java.io.*;
import java.util.Scanner;

class Prac11Client
{
    public static void main(String args[]) throws Exception
    {
        Socket s = new Socket("localhost", 8080);

        DataInputStream in = new DataInputStream(s.getInputStream());
        DataOutputStream out = new DataOutputStream(s.getOutputStream());

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Arithmetic Calculator");
        System.out.println("2. Trigonometry Calculator");

        System.out.print("Enter type: ");
        int type = sc.nextInt();

        out.writeInt(type);

        if(type == 1)
        {
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");

            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            System.out.print("Enter two numbers: ");
            double a = sc.nextDouble();
            double b = sc.nextDouble();

            out.writeInt(ch);
            out.writeDouble(a);
            out.writeDouble(b);
        }
        else if(type == 2)
        {
            System.out.println("1. Sine");
            System.out.println("2. Cosine");
            System.out.println("3. Tangent");

            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            System.out.print("Enter angle in degrees: ");
            double angle = sc.nextDouble();

            out.writeInt(ch);
            out.writeDouble(angle);
        }

        out.flush();

        System.out.println(in.readUTF());

        s.close();
    }
}
