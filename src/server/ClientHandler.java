package server;

import java.io.IOException;
import java.net.Socket;
import common.ObjectStreamConnection;
import common.VotePackage;
import common.ElectionData;
import java.util.Arrays;

public class ClientHandler implements Runnable {

    private final Socket clientSocket;

    public ClientHandler(Socket socket) {
        this.clientSocket = socket;
    }

    @Override
    public void run() {
        ObjectStreamConnection connection = null;
        try {
        
            long myId = Thread.currentThread().threadId(); 
            System.out.println("[Thread-" + myId + "] Iniciando atendimento ao cliente...");

            connection = new ObjectStreamConnection(clientSocket);

            // --- SIMULAÇÃO DO PROTOCOLO (A ser expandido pela Pessoa 3) ---
            
            ElectionData election = new ElectionData(
                "Qual a melhor linguagem?",
                Arrays.asList("Java", "Python", "C++", "Rust") 
            );
            connection.send(election);
            System.out.println("[Thread-" + myId + "] Dados da eleição enviados.");

            Object received = connection.receive();
            
            if (received instanceof VotePackage) {
                VotePackage vote = (VotePackage) received;
                System.out.println("[Thread-" + myId + "] Voto recebido! CPF: " + vote.getCpf() + " - Opção: " + vote.getSelectedOption());
            }
            
        } catch (Exception e) {
            long myId = Thread.currentThread().threadId();
            System.err.println("[Thread-" + myId + "] Erro na comunicação: " + e.getMessage());
        } finally {
            try {
                if (connection != null) connection.close();
                else if (clientSocket != null) clientSocket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
          
            System.out.println("[Thread-" + Thread.currentThread().threadId() + "] Cliente desconectado.");
        }
    }
}