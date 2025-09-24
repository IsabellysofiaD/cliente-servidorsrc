import java.net.*;
import java.io.*;
public class Servidor8 {
    public static void main(String[] args) throws Exception {








        ServerSocket servidor8 = new ServerSocket(54107);
        System.out.println("Servidor esperando...");




        Socket socket = servidor8.accept();// Aceitando requisições
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);




        String msg;
        while ((msg = in.readLine()) != null) { // Enquanto tiver mensagem executa-as
            System.out.println("Cliente: " + msg);




            if(msg.contains("\"acao\":\"minusculo\",\"texto\":\"PYTHONLEGAL\"" )){




                String minusculo;
                minusculo = msg.replaceAll("[^a-zA-Z]", " ").trim();//10 2 dentro da variavel numero




                //separar em partes
                String[] partes; //uso o [] para guardar mais de um valor na String
                partes = minusculo.split("\\s+"); // separa os numeros pelo espaço


                out.println(partes[3].toLowerCase());




                //intn;//n = Integer.parseInt(partes[0]);  //{ Converte string para int//double total = n*n;


                out.println("Aqui esta em minusculo: "+partes[3]  ); // resposta simples
            }
            if (msg.equalsIgnoreCase("sair")) break;
        }




        socket.close();
        servidor8.close();
    }




}
