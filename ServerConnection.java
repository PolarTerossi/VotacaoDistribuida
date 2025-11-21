package server.network;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

// Assumindo que a Pessoa 1 criou 'common.network.NetworkPrimitive'

public class ServerConnection extends NetworkPrimitive { // extends NetworkPrimitive (aguardando Pessoa 1)

    private ServerSocket serverSocket;
    private boolean isRunning;
    private final int port;
    
    // Pool de threads para gerenciar múltiplas conexões sem travar o servidor
    // Requisito: Multithreading [cite: 5, 8, 35]
    private final ExecutorService threadPool; 

    public ServerConnection(int port) {
        this.port = port;
        this.threadPool = Executors.newCachedThreadPool(); // Cria threads conforme necessário
    }

    public void startServer() {
        try {
            // Requisito: Comunicação via TCP/IP [cite: 4, 32]
            serverSocket = new ServerSocket(port);
            isRunning = true;
            System.out.println("[Server] Server started on port: " + port);
            System.out.println("[Server] Waiting for clients...");

            while (isRunning) {
                try {
                    // O método accept() bloqueia até um cliente conectar
                    Socket clientSocket = serverSocket.accept();
                    System.out.println("[Server] New client connected: " + clientSocket.getInetAddress());

                    // Aqui instanciamos o seu ClientHandler (tarefa abaixo)
                    ClientHandler handler = new ClientHandler(clientSocket);
                    
                    // Iniciamos a thread dedicada para este cliente
                    threadPool.execute(handler);

                } catch (IOException e) {
                    if (isRunning) {
                        System.err.println("[Server] Error accepting client connection: " + e.getMessage());
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("[Server] Could not start server: " + e.getMessage());
        }
    }

    public void stopServer() {
        isRunning = false;
        try {
            if (serverSocket != null && !serverSocket.isClosed()) {
                serverSocket.close();
            }
            threadPool.shutdown();
            System.out.println("[Server] Server stopped.");
        } catch (IOException e) {
            System.err.println("[Server] Error closing server: " + e.getMessage());
        }
    }
}