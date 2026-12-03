package trabalho_avaliativo_1;
import java.io.*;
import java.net.*;

public class Cliente {
	 public static void main(String[] args) {
	        String hostName = "127.0.0.1";
	        int port = 65432;

	        try (Socket socket = new Socket(hostName, port)) {
	            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
	            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
	            BufferedReader stdIn = new BufferedReader(new InputStreamReader(System.in));

	            System.out.print("Digite um CPF para verificação (somente números): ");
	            String cpf = stdIn.readLine();

	            out.println(cpf);

	            String response = in.readLine();
	            System.out.println("Resposta do servidor: " + response);

	        } catch (UnknownHostException e) {
	            System.err.println("Servidor desconhecido: " + e.getMessage());
	        } catch (IOException e) {
	            System.err.println("Erro de I/O ao comunicar com o servidor: " + e.getMessage());
	        }
	    }
}

