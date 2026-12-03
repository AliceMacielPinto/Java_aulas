package trabalho_avaliativo_2;

import java.io.ObjectInputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {
    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(12345)) {
            System.out.println("Servidor aguardando conexão...");
            while (true) {
                try (Socket socket = serverSocket.accept();
                     ObjectInputStream input = new ObjectInputStream(socket.getInputStream())) {
                     
                    Pessoa pessoa = (Pessoa) input.readObject();
                    System.out.println("Dados recebidos: Nome - " + pessoa.getNome() + ", Idade - " + pessoa.getIdade());
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
