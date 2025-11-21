package server.network;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

// Requisito: Implementação de atendimento multithread (Runnable) [cite: 35]
public class ClientHandler implements Runnable {

    private final Socket clientSocket;
    private ObjectOutputStream out; // Para enviar dados ao cliente
    private ObjectInputStream in;   // Para receber dados do cliente

    // Referência para a lógica de negócio (Pessoa 3)
    // private ElectionManager electionManager; 

    public ClientHandler(Socket socket) {
        this.clientSocket = socket;
        // this.electionManager = ElectionManager.getInstance(); (Exemplo de integração futura)
    }

    @Override
    public void run() {
        try {
            // Configurar streams. IMPORTANTE: Crie o Output antes do Input para evitar Deadlock de cabeçalho.
            out = new ObjectOutputStream(clientSocket.getOutputStream());
            out.flush(); // Envia o cabeçalho imediatamente
            in = new ObjectInputStream(clientSocket.getInputStream());

            // Lógica de conversação (Protocolo)
            // Loop principal de comunicação com este cliente específico
            boolean connected = true;
            
            while (connected) {
                try {
                    // Passo 1: Ler o objeto enviado pelo cliente
                    Object receivedObject = in.readObject();

                    // Passo 2: Decidir o que fazer com o objeto (Aqui entra a Pessoa 3)
                    // Exemplo: if (receivedObject instanceof VotePackage) { ... }
                    
                    System.out.println("[Server-Thread] Received object from client: " + receivedObject.getClass().getSimpleName());

                    // TODO: Chamar lógica da Pessoa 3 para processar o voto ou validação
                    // Exemplo: Response response = electionManager.processVote((VotePackage) receivedObject);
                    // out.writeObject(response);

                } catch (ClassNotFoundException e) {
                    System.err.println("[Server-Thread] Unknown object received: " + e.getMessage());
                } catch (IOException e) {
                    // Cliente desconectou
                    System.out.println("[Server-Thread] Client disconnected.");
                    connected = false;
                }
            }

        } catch (IOException e) {
            System.err.println("[Server-Thread] Error in client stream: " + e.getMessage());
        } finally {
            closeConnection();
        }
    }

    private void closeConnection() {
        try {
            if (in != null) in.close();
            if (out != null) out.close();
            if (clientSocket != null) clientSocket.close();
        } catch (IOException e) {
            System.err.println("[Server-Thread] Error closing resources.");
        }
    }
}