package common;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.net.Socket;

/**
 * A concrete implementation of NetworkPrimitive using Java Sockets
 * and ObjectInput/OutputStreams over TCP.
 */
public class ObjectStreamConnection extends NetworkPrimitive {

    private final Socket socket;
    private final ObjectOutputStream outStream;
    private final ObjectInputStream inStream;

    /**
     * Wraps an existing, connected Socket to establish object streams.
     * This constructor is typically used by the Server after accepting a connection.
     *
     * @param socket The connected client socket.
     * @throws IOException if stream headers cannot be written or read.
     */
    public ObjectStreamConnection(Socket socket) throws IOException {
        this.socket = socket;

        /*
         * CRITICAL: The ObjectOutputStream must be created and flushed *before*
         * the ObjectInputStream. This ensures the stream headers are written
         * and avoids a potential deadlock when the other side does the same.
         */
        this.outStream = new ObjectOutputStream(socket.getOutputStream());
        this.outStream.flush(); // Send header
        this.inStream = new ObjectInputStream(socket.getInputStream());
    }

    /**
     * Sends a serializable object to the connected peer.
     *
     * @param data The object to be sent.
     * @throws IOException if the object cannot be written or a network error occurs.
     */
    @Override
    public void send(Serializable data) throws IOException {
        outStream.writeObject(data);
        outStream.flush(); // Ensure the object is sent immediately
    }

    /**
     * Receives a serializable object from the connected peer.
     * This is a blocking operation.
     *
     * @return The object read from the stream.
     * @throws IOException            if a network or stream error occurs.
     * @throws ClassNotFoundException if the class of the received object cannot be found.
     */
    @Override
    public Object receive() throws IOException, ClassNotFoundException {
        return inStream.readObject();
    }

    /**
     * Closes the socket and both object streams.
     *
     * @throws IOException if an error occurs while closing resources.
     */
    @Override
    public void close() throws IOException {
        // Close streams in reverse order of creation (optional, but good practice)
        try (inStream; outStream; socket) {
            // Using try-with-resources, resources are closed automatically.
            // Explicitly closing socket will also close its associated streams,
            // but closing all is safer.
        }
    }

    /**
     * Checks if the underlying socket connection is active.
     *
     * @return true if the socket is not null, connected, and not closed.
     */
    @Override
    public boolean isConnected() {
        return socket != null && socket.isConnected() && !socket.isClosed();
    }
}