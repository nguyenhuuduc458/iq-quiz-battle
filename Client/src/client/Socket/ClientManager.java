/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package client.Socket;

import utils.Interfaces.Action;
import utils.Env.Const;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;

/**
 *
 * @author nguyen huu duc
 */
public class ClientManager {

    private Socket socket;
    private int port;
    private String hostname;
    private BufferedReader receive;
    private BufferedWriter send;

    private static volatile ClientManager INSTANCE = null;

    public static ClientManager getInstance() {
        if (INSTANCE == null) {
            synchronized(ClientManager.class) {
                if (INSTANCE == null) {
                    INSTANCE = new ClientManager(Const.HOSTNAME, Const.PORT);
                }
            }
        } 
        return INSTANCE;
    }

    private ClientManager(String hostname, int port) {
        this.port = port;
        this.hostname = hostname;
    }

    public void runClient(Action action) {
        System.out.println("==========Client side=========");
        openConnection();
        action.executeAction(send, receive);
        //closeConnection();
    }

    public void openConnection() {
        try {
            socket = new Socket(hostname, port);
            send = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
            receive = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            System.out.println("Client is listenning on port: " + socket.getLocalPort());
            System.out.println("Connect to server: " + socket.getRemoteSocketAddress());
        } catch (IOException e) {
            System.out.println("Error when connect to server: " + e.getMessage());
        }
    }

    public void closeConnection() {
        try {
            if (send != null) {
                send.close();
            }
            if (receive != null) {
                receive.close();
            }
            if (!socket.isClosed()) {
                socket.close();
            }
            System.out.println("Client quited!");
        } catch (IOException ex) {
            System.out.println("Error closing: " + ex.getMessage());
        }
    }

}
