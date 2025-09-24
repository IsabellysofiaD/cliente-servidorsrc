import java.net.*;
import java.io.*;

public class Servidor2 {
    public static void main(String[] args) throws Exception {




        ServerSocket servidor2 = new ServerSocket(54107);
        System.out.println("Servidor esperando...");


        Socket socket = servidor2.accept();// Aceitando requisições
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);


        String msg;
        while ((msg = in.readLine()) != null) { // Enquanto tiver mensagem executa-as
            System.out.println("Cliente: " + msg);


            if(msg.contains("\"acao\":\"olá\",\"nome\"" )){


                String pessoa;
                pessoa = msg.replaceAll("[^a-zA-Z]", " ").trim();//10 2 dentro da variavel numero


                //separar em partes
                String[] partes; //uso o [] para guardar mais de um valor na String
                partes = pessoa.split("\\s+"); // separa os numeros pelo espaço






                //int n;//n = Integer.parseInt(partes[0]);  //{ Converte string para int//double total = n*n;




                out.println("olá "+partes[3] + " Seja bem vinda" ); // resposta simples
            }
            if (msg.equalsIgnoreCase("sair")) break;
        }


        socket.close();
        servidor2.close();
    }


}





