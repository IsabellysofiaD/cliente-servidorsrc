import java.net.*;
import java.io.*;

public class Servidor10 {
    public static void main(String[] args) throws Exception {


        ServerSocket servidor10 = new ServerSocket(54107);
        System.out.println("Servidor esperando...");




        Socket socket = servidor10.accept();// Aceitando requisições
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);




        String msg;
        while ((msg = in.readLine()) != null) { // Enquanto tiver mensagem executa-as
            System.out.println("Cliente: " + msg);




            if(msg.contains("\"acao\":\"boasvindas\"")){


                String nome;
                nome = msg.replaceAll("[^a-zA-Z]", " ").trim();//10 2 dentro da variavel numero


                //separar em partes
                String[] partes; //uso o [] para guardar mais de um valor na String
                partes = nome.split("\\s+"); // separa os numeros pelo espaço
                String nome_pessoa;
                nome_pessoa=partes[2];


                String idade;
                idade = msg.replaceAll("[^1-9]","").trim();
                String[] parte;
                parte = idade.split("\\s+");
                String idade_pessoa;
                idade_pessoa=parte[0];


                //String a;


                //a = partes[3];
                //a = new StringBuilder(a).reverse().toString();


                //intn;//n = Integer.parseInt(partes[0]);  //{ Converte string para int//double total = n*n;




                out.println("Bem Vindo: " + partes[2] + " você tem " + parte[0] + " anos "); // resposta simples
            }
            if (msg.equalsIgnoreCase("sair")) break;
        }








        socket.close();
        servidor10.close();
    }








}
