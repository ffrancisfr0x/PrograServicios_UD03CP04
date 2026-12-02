import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Random;

public class ServidorClavesTCP {
    public static int PUERTO = 5100;
    public static String MAYUSCULAS = "ABCDEFGHIJKLMNÑOPQRSTUVWXYZ";
    public static String MINUSCULAS = "abcdefghijklmnopqrstuvwxyz";
    public static String NUMEROS = "0123456789";
    public static String SIMBOLOS = "!@#$%^&*()-+";

    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PUERTO)) {

            System.out.println("ServidorClavesTCP escuchando en el puerto: " + PUERTO);

            try (Socket socket = serverSocket.accept();
                 PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
                 BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

                System.out.println("Cliente conectado desde " + socket.getInetAddress().getHostName());

                String respuesta;
                while ((respuesta = in.readLine()) != null) {
                    System.out.println("Recibido: " + respuesta);

                    switch (respuesta) {
                        case "1" -> {
                            String resultado = evaluarContraseña(in.readLine());
                            out.println(resultado);
                        }
                        case "2" -> {
                            String resultado = generarContraseña(in.readLine());
                            out.println(resultado);
                        }
                        case "3" -> {
                            out.println("Adios");
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static String evaluarContraseña(String contraseña) {
        if (contraseña.length() >= 8 && contraseña.contains(MAYUSCULAS) && contraseña.contains(MINUSCULAS) && contraseña.contains(NUMEROS)) {
            return "FUERTE";
        } else if (contraseña.length() >= 6) {
            return "MEDIA";
        } else {
            return "DEBIL";
        }
    }

    private static String generarContraseña(String longitud) {
        Random random = new Random();
        int longi = Integer.parseInt(longitud);
        StringBuilder sb = new StringBuilder();

        if (longi >= 8 && longi <= 32) {
            for (int i = 0; i < longi; i++) {
                int mayusMinNumSim = random.nextInt(4);
                switch (mayusMinNumSim) {
                    case 0:
                        sb.append(MAYUSCULAS.charAt(random.nextInt(MAYUSCULAS.length())));
                        break;
                    case 1:
                        sb.append(MINUSCULAS.charAt(random.nextInt(MINUSCULAS.length())));
                        break;
                    case 2:
                        sb.append(NUMEROS.charAt(random.nextInt(NUMEROS.length())));
                        break;
                    case 3:
                        sb.append(SIMBOLOS.charAt(random.nextInt(SIMBOLOS.length())));
                        break;
                }
            }
            return sb.toString();

        } else {
            return "Longitud incorrecta";
        }
    }
}
