package io.github.alf188.WebsocketServer.util.messages;

import io.github.alf188.WebsocketServer.util.User;

public record Message(String messageType, User user, String message) {
}
