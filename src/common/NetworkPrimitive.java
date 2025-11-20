package common;

import java.io.IOException;
import java.io.Serializable;

/**
 * Abstract contract for network communication primitives.
 * This class defines the standard operations (send, receive, close)
 * required for any object-based network connection in this system.
 */
public abstract class NetworkPrimitive {

    /**
     * Sends a serializable object over the network.
     *
     * @param data The object to be sent.
     * @throws IOException if a network or stream error occurs.
     */
    public abstract void send(Serializable data) throws IOException;

    /**
     * Receives a serializable object from the network.
     * This is a blocking operation.
     *
     * @return The object read from the stream.
     * @throws IOException            if a network or stream error occurs.
     * @throws ClassNotFoundException if the class of the received object cannot be found.
     */
    public abstract Object receive() throws IOException, ClassNotFoundException;

    /**
     * Closes the connection and all associated streams.
     *
     * @throws IOException if an error occurs while closing resources.
     */
    public abstract void close() throws IOException;

    /**
     * Checks if the underlying connection is active and open.
     *
     * @return true if connected, false otherwise.
     */
    public abstract boolean isConnected();
}