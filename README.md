# WebsocketServer
[![Maven Central](https://img.shields.io/maven-central/v/io.github.alf188/WebsocketServer)](https://central.sonatype.com/artifact/io.github.alf188/WebsocketServer)
[![MIT License](https://img.shields.io/badge/License-MIT-green.svg)](https://choosealicense.com/licenses/mit/)

A simple Java Websocket server extended from https://github.com/tootallnate/java-websocket
## Installation

**Maven**

To use maven, add this dependency to your pom.xml:

```code
<dependency>
    <groupId>io.github.alf188</groupId>
    <artifactId>WebsocketServer</artifactId>
    <version>1.0.1</version>
</dependency>
```



## Usage/Examples

```java
public class SimpleServer extends WebsocketServer {
    public SimpleServer(InetSocketAddress address) {
        super(address);
    }

    @Override
    public void onOpen(WebSocket conn, ClientHandshake handshake) {
        super.onOpen(conn, handshake);
    }

    @Override
    public void onClose(WebSocket conn, int code, String reason, boolean remote) {
        super.onClose(conn, code, reason, remote);
    }

    @Override
    public void onMessage(WebSocket conn, String message) {
        super.onMessage(conn, message);
    }

    @Override
    public void onError(WebSocket conn, Exception ex) {
        super.onError(conn, ex);
    }

    @Override
    public void onStart() {
        super.onStart();
    }
}
```

Examples coming soon!
