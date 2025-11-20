package server;

import java.net.ServerSocket;
import java.net.Socket;
import java.util.Arrays;

import common.ElectionData;
import common.ObjectStreamConnection;
import common.VotePackage;

public class ServerMain {

    public static void main(String[] args) {
        System.out.println("Server: Starting...");

        try (ServerSocket serverSocket = new ServerSocket(5000)) {
            System.out.println("Server: Waiting for connections on port 5000...");

            Socket socket = serverSocket.accept();
            System.out.println("Server: Client connected: " + socket.getInetAddress());

            ObjectStreamConnection connection = new ObjectStreamConnection(socket);

            ElectionData election = new ElectionData(
                "What is the best programming language?",
                Arrays.asList("Java", "Python", "C++", "Rust")
            );
            
            System.out.println("Server: Sending election data...");
            connection.send(election);

            System.out.println("Server: Waiting for vote...");
            VotePackage vote = (VotePackage) connection.receive();

            System.out.println("Server: Vote received from CPF: " + vote.getCpf());
            System.out.println("Server: Option selected: " + vote.getSelectedOption());

            connection.close();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}