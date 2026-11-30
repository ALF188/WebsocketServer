package io.github.alf188.WebsocketServer.util;

import com.google.gson.JsonObject;

public class Constants {
    /**
     * System {@link User} object for outgoing system messages
     */
    public static final User SYSTEM_USER = new User("SYSTEM", new JsonObject());

    static {
        SYSTEM_USER.addProperty("username", "SYSTEM");
    }
}
