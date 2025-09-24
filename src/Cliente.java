import java.net.*;
import java.io.*;
//import com.google.gson.*;


public class Cliente {
    public static void main(String[] args) throws Exception {




        Socket socket = new Socket("10.106.208.18", 12345);
        //mandar mensagem (out.print):
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        //recebe mensagem (in):
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        //ta lendo do teclado (recebe do teclado); sendo out, in e teclado uma variavel que pode mudar
        BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in));


        String msg;
        while (true) {
            System.out.print("Digite o JSON com os valores ou digite sair: ");
            msg = teclado.readLine(); //digita o JSON { chave : valor}
            out.println(msg); //envia o Json para o servidor


            String resposta = in.readLine(); //recebe a resposta do servidor
            System.out.println("Servidor: " + resposta); //mostra a resposta


            if (msg.equalsIgnoreCase("sair")) break;
        }


        socket.close();
    }
}

