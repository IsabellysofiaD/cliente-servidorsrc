import java.net.*;
import java.io.*;


public class Servidor {
    public static void main(String[] args) throws Exception {
        ServerSocket servidor = new ServerSocket(12345);
        System.out.println("Servidor esperando...");


        Socket socket = servidor.accept(); //estou aceitando requisições
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);


        String msg;//variavel
        while ((msg = in.readLine()) != null) { //enquanto tiver chegando mensagem vai executando/lendo elas
            System.out.println("Cliente: " + msg);


            if (msg.contains("\"acao\":\"divisao\"")) { //ve se na mensagem tem a variavel acao


                String numeros;
                numeros = msg.replaceAll("[^0-9]", " ").trim();//substitue tudo que nao for numero por espaço " ", que esta entre 0 e 9, e guarda os numero dentro da variavel numeros


                //separar em partes
                String[] partes; //quando vamos guardar mais de um valor na string usamos [], nesse caso vai ser o 10 e 2
                partes = numeros.split("\\s+"); //separa os numeros pelo espaço, se fosse pra pular linha (enter) seria \\t+


                int a, b; // a vai receber 10 (acao) e b vai receber 2(divisao)
                //coverter de string para int
                a = Integer.parseInt(partes[0]); // a vai receber o primeiro valor na posição 0
                b = Integer.parseInt(partes[1]); //b vai receber o segundo valor na posição 1


                double total = a / b;
                out.println("Resultado: " + total); // resposta simples
            }


            if (msg.equalsIgnoreCase("sair")) break;
        }


        socket.close();
        servidor.close();
    }
}
