import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class ClienteClavesTCP {
    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 5100);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             Scanner teclado = new Scanner(System.in)){

            boolean salir = false;

            System.out.println("Conectado al servicio de contraseñas");

            while(!salir){
                System.out.println("\n1. Evaluar contraseña");
                System.out.println("2. Generar contraseña");
                System.out.println("3. Salir");

                String opcion = teclado.nextLine();

                switch (opcion) {
                    case "1" -> {
                        System.out.print("Introduce la contraseña a evaluar: ");
                        out.println("1");
                        out.println(teclado.nextLine());
                        System.out.println("Respuesta: " + in.readLine());
                    }
                    case "2" -> {
                        System.out.print("Introduce la longitud de la contraseña (8-32): ");
                        out.println("2");
                        out.println(teclado.nextLine());
                        System.out.println("Respuesta: " + in.readLine());
                    }
                    case "3" -> {
                        out.println("3");
                        salir = true;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
