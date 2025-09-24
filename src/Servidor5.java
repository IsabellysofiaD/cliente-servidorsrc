import java.net.*;
import java.io.*;

public class Servidor5 {
    public static void main(String[] args) throws Exception {


        ServerSocket servidor5 = new ServerSocket(54107);
        System.out.println("Servidor esperando...");




        Socket socket = servidor5.accept();// Aceitando requisições
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);




        String msg;
        while ((msg = in.readLine()) != null) { // Enquanto tiver mensagem executa-as
            System.out.println("Cliente: " + msg);




            if(msg.contains("\"acao\":\"subtracao\"" )){






                String numeros;
                numeros = msg.replaceAll("[^0-9]", " ").trim();//10 2 dentro da variavel numero




                //separar em partes
                String[] partes; //uso o [] para guardar mais de um valor na String
                partes = numeros.split("\\s+"); // separa os numeros pelo espaço








                int a, b;
                a = Integer.parseInt(partes[0]);
                b = Integer.parseInt(partes[1]);




                double total = a - b;
                out.println("Resultado: " + total); // resposta simples
            }
            if (msg.equalsIgnoreCase("sair")) break;
        }




        socket.close();
        servidor5.close();
    }




}
