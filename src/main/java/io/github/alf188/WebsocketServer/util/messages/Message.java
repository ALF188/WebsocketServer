package io.github.alf188.WebsocketServer.util.messages;

import io.github.alf188.WebsocketServer.util.User;

/**
 * Message object to hold JSON information to send to clients
 * @param messageType Type of message
 * @param user {@link User} object to hold user information
 * @param message Data in message
 */
public record Message(String messageType, User user, String message) {
}
