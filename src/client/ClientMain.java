// Em: src/client/ClientMain.java
package client;

import java.net.Socket;
import common.ElectionData;
import common.ObjectStreamConnection;
import common.VotePackage;

public class ClientMain {

    public static void main(String[] args) {
        System.out.println("Client: Starting...");

        try {
            Socket socket = new Socket("localhost", 5000);
            
            ObjectStreamConnection connection = new ObjectStreamConnection(socket);
            System.out.println("Client: Connected to server.");

            ElectionData election = (ElectionData) connection.receive();
            System.out.println("Client: Question received: " + election.getQuestion());
            System.out.println("Client: Options: " + election.getOptions());

            System.out.println("Client: Sending vote...");
            VotePackage vote = new VotePackage("123.456.789-00", "Java");
            connection.send(vote);
            
            System.out.println("Client: Vote sent. Exiting.");
            connection.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}