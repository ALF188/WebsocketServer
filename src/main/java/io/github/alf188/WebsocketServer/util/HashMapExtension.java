package io.github.alf188.WebsocketServer.util;

import lombok.experimental.ExtensionMethod;
import org.java_websocket.WebSocket;

import java.util.HashMap;

/**
 * QoL class to make it easier to add and remove from the connection list
 */
@ExtensionMethod({WebsocketExtension.class})
public class HashMapExtension {

    /**
     * Add connection to HashMap
     * @param hashMap Extension type for Lombok Extensions
     * @param conn Websocket to add
     */
    public static void put(HashMap<String, WebSocket> hashMap, WebSocket conn) {
        hashMap.put(conn.get().id(), conn);
    }
    /**
     * Remove connection from HashMap
     * @param hashMap Extension type for Lombok Extensions
     * @param conn Websocket to remove
     */
    public static void remove(HashMap<String, WebSocket> hashMap, WebSocket conn) {
        hashMap.remove(conn.get().id());
    }
}
