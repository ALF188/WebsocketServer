package io.github.alf188.WebsocketServer.util.messages;

import io.github.alf188.WebsocketServer.util.User;
import io.github.alf188.WebsocketServer.util.WebsocketExtension;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import lombok.experimental.ExtensionMethod;
import org.java_websocket.WebSocket;

/**
 * Static class to handle preparing messages for sending
 */
@ExtensionMethod({WebsocketExtension.class})
public class MessageHandler {
    private static final Gson gson = new Gson();

    /**
     * Prepares message to send
     * @param messageType Type of message
     * @param session WebSocket connection
     * @param message Data for message
     * @return JSON object of outgoing message in a String
     */
    public static String sendMessage(String messageType, WebSocket session, String message) {
        Message output = new Message(messageType, session.getAttachment(), message);

        return gson.toJson(output);
    }

    /**
     * Prepares message to send
     * @param messageType Type of message
     * @param user {@link User} object of outgoing message
     * @param message Data for message
     * @return JSON object of outgoing message in a String
     */
    public static String sendMessage(String messageType, User user, String message) {
        Message output = new Message(messageType, user, message);

        return gson.toJson(output);
    }

    /**
     * Prepares message to send
     * @param messageType Type of message
     * @param session WebSocket connection
     * @param message Object being sent
     * @return JSON object of outgoing message in a String
     */
    public static String sendMessage(String messageType, WebSocket session, JsonObject message) {
        String jsonMessage = gson.toJson(message);
        return sendMessage(messageType, session, jsonMessage);
    }

    /**
     * Prepares message to send
     * @param messageType Type of message
     * @param user {@link User} object of outgoing message
     * @param message Object being sent
     * @return JSON object of outgoing message in a String
     */
    public static String sendMessage(String messageType, User user, JsonObject message) {
        String jsonMessage = gson.toJson(message);
        return sendMessage(messageType, user, jsonMessage);
    }
}
