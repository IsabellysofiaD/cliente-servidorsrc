import java.net.*;
import java.io.*;
public class Servidor9 {
    public static void main(String[] args) throws Exception {


        ServerSocket servidor9 = new ServerSocket(54107);
        System.out.println("Servidor esperando...");




        Socket socket = servidor9.accept();// Aceitando requisições
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);




        String msg;
        while ((msg = in.readLine()) != null) { // Enquanto tiver mensagem executa-as
            System.out.println("Cliente: " + msg);




            if(msg.contains("\"acao\":\"inverter\"" )){


                String inverter;
                inverter = msg.replaceAll("[^a-z]", " ").trim();//10 2 dentro da variavel numero






                //separar em partes
                String[] partes; //uso o [] para guardar mais de um valor na String
                partes = inverter.split("\\s+"); // separa os numeros pelo espaço


                String a;
                a = partes[3];
                a = new StringBuilder(a).reverse().toString();


                //intn;//n = Integer.parseInt(partes[0]);  //{ Converte string para int//double total = n*n;




                out.println("texto invertido: "+a ); // resposta simples
            }
            if (msg.equalsIgnoreCase("sair")) break;
        }








        socket.close();
        servidor9.close();
    }








}
