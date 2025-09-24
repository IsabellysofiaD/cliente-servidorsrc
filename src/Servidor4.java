import java.net.*;
import java.io.*;


        public class Servidor4 {
    public static void main(String[] args) throws Exception {


        ServerSocket servidor4 = new ServerSocket(54107);
        System.out.println("Servidor esperando...");


        Socket socket = servidor4.accept();// Aceitando requisições
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);


        String msg;
        while ((msg = in.readLine()) != null) { // Enquanto tiver mensagem executa-as
            System.out.println("Cliente: " + msg);


            if (msg.contains("\"acao\":\"dobro\",\"n\"")) {


                String numeros;
                numeros = msg.replaceAll("[^0-9]", " ").trim();//10 2 dentro da variavel numero


                //separar em partes
                String[] partes; //uso o [] para guardar mais de um valor na String
                partes = numeros.split("\\s+"); // separa os numeros pelo espaço


                int n;


                n = Integer.parseInt(partes[0]);  //{ Converte string para int


                double total = n * 2;
                out.println("Resultado: " + total); // resposta simples
            }


            socket.close();
            servidor4.close();
        }
    }



    }

