package trabalho_avaliativo_1;

import java.io.*;
import java.net.*;

public class Servidor {
	public static void main(String[] args) {
        int port = 65432; 

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Servidor ouvindo na porta " + port);

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Cliente conectado: " + clientSocket.getInetAddress());

                BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);

                String cpf = in.readLine();
                System.out.println("CPF recebido: " + cpf);

                String response = isCpfValid(cpf) ? "Este CPF é válido" : "Este CPF é inválido";

                out.println(response);

                clientSocket.close();
                System.out.println("Conexão com o cliente encerrada.");
            }
        } catch (IOException e) {
            System.out.println("Erro no servidor: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static boolean isCpfValid(String cpf) {
        if (cpf == null || cpf.length() != 11 || cpf.matches("(\\d)\\1{10}")) {
            return false;
        }

        try {
            int[] cpfArray = new int[11];
            for (int i = 0; i < 11; i++) {
                cpfArray[i] = Integer.parseInt(cpf.substring(i, i + 1));
            }

            int digito1 = calcularDigitoVerificador(cpfArray, 9);
            int digito2 = calcularDigitoVerificador(cpfArray, 10);

            return cpfArray[9] == digito1 && cpfArray[10] == digito2;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private static int calcularDigitoVerificador(int[] cpf, int tamanho) {
        int soma = 0;
        for (int i = 0; i < tamanho; i++) {
            soma += cpf[i] * ((tamanho + 1) - i);
        }
        int resto = (soma * 10) % 11;
        return (resto == 10) ? 0 : resto;
    }
}
