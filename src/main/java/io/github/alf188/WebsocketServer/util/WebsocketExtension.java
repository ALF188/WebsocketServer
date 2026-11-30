package io.github.alf188.WebsocketServer.util;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import org.java_websocket.WebSocket;

import java.util.List;

/**
 * QoL Class to make it easier to get and set {@link User} objects based on {@link WebSocket} connection
 */
public class WebsocketExtension {
    static Gson gson = new Gson();

    /**
     * Gets property of {@link User} object
     * @param webSocket Extension type for Lombok Extensions
     * @param property Name of property
     * @return Property data
     * @param <T> Returns data as the type of the property
     */
    @SuppressWarnings("unchecked")
    public static <T> T getProperty(WebSocket webSocket, String property) {
        JsonPrimitive element = webSocket.<User>getAttachment().get(property).getAsJsonPrimitive();

        if (element == null || element.isJsonNull()) {
            return null;
        }
        if (element.isJsonPrimitive()) {
            JsonPrimitive p = element.getAsJsonPrimitive();
            if (p.isString())  return (T) p.getAsString();
            if (p.isBoolean()) return (T) Boolean.valueOf(p.getAsBoolean());
            if (p.isNumber())  return (T) p.getAsNumber();
        }
        if (element.isJsonArray()) {
            return (T) gson.fromJson(element, List.class);
        }
        return (T) element;
    }

    /**
     * Sets custom property on client
     * @param webSocket Extension type for Lombok Extensions
     * @param property Property name to add
     * @param value Property data to add, must be of type {@link String}, {@link Boolean}, {@link Number}, {@link Character}, or {@link JsonElement}
     * @throws IllegalArgumentException If value isn't a valid type
     */
    public static void setProperty(WebSocket webSocket, String property, Object value) throws IllegalArgumentException {
        JsonObject properties = get(webSocket).properties();

        switch (value) {
                case String s -> properties.addProperty(property, s);
                case Boolean b -> properties.addProperty(property, b);
                case Number number -> properties.addProperty(property, number);
                case Character c -> properties.addProperty(property, c);
                case null, default ->
                        throw new IllegalArgumentException("Invalid Object. Must be of type: String, Boolean, Number, or Character");
            }

    }

    /**
     * Gets the {@link User} object associated with the {@link WebSocket} connection
     * @param webSocket Extension type for Lombok Extensions
     * @return {@link User} object
     */
    public static User get(WebSocket webSocket) {
        return webSocket.<User>getAttachment();
    }
}
