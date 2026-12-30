package dev.ajram;

import java.io.ByteArrayInputStream;
import java.net.ServerSocket

/**
 * Hello world!
 */
public class RedisServer {
    
    private final static int PORT = 6380;

    public static void main(String[] args) {
        System.out.println("Hello World!");
    }

    public static void createConnection(){

        SeverSocket socket = new ServerSocket(PORT);

    }
}
