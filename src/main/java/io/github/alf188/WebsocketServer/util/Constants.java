package io.github.alf188.WebsocketServer.util;

import com.google.gson.JsonObject;

public class Constants {
    public static final User SYSTEM_USER = new User("SYSTEM", new JsonObject());

    static {
        SYSTEM_USER.addProperty("username", "SYSTEM");
    }
}
