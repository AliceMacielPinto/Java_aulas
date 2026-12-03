package trabalho_avaliativo_2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.net.Socket;

public class Cliente extends JFrame implements Serializable  {
    private static final long serialVersionUID = 1L; 

    private JTextField nomeField;
    private JTextField idadeField;
    private JTextArea retornoArea;

    public Cliente() {
        setTitle("Cliente");
        setSize(300, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        JLabel nomeLabel = new JLabel("Nome:");
        nomeField = new JTextField(20);
        
        JLabel idadeLabel = new JLabel("Idade:");
        idadeField = new JTextField(20);
        
        JLabel retornoLabel = new JLabel("Retorno do Servidor:");
        retornoArea = new JTextArea(5, 30);
        retornoArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(retornoArea);

        JButton enviarButton = new JButton("Enviar");
        enviarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                enviarDados();
            }
        });

        add(nomeLabel);
        add(nomeField);
        add(idadeLabel);
        add(idadeField);
        add(retornoLabel);
        add(scrollPane);
        add(enviarButton);

        setVisible(true);
    }

    private void enviarDados() {
        String nome = nomeField.getText();
        int idade = Integer.parseInt(idadeField.getText());
        
        Pessoa pessoa = new Pessoa(nome, idade);

        try (Socket socket = new Socket("127.0.0.1", 12345);
             ObjectOutputStream output = new ObjectOutputStream(socket.getOutputStream())) {
             
            output.writeObject(pessoa);
            retornoArea.setText("Recebido do servidor:\nDados recebidos corretamente!");
        } catch (Exception ex) {
            retornoArea.setText("Erro ao enviar dados: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Cliente::new);
    }
}
