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
import java.net.ConnectException;
import java.net.Socket;
import java.net.UnknownHostException;
import javax.swing.JOptionPane;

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
        } catch(UnknownHostException e) {
            System.out.println("Host không hợp lệ");
            JOptionPane.showMessageDialog(null, "Không tồn tại địa chỉ host để kết nối đến server");
        } catch(ConnectException e) {
            System.out.println("Server đang offline vui lòng truy cập lại sau: " + e.getMessage());
            JOptionPane.showMessageDialog(null, "Server đang offline vui lòng truy cập lại sau");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        } catch(NullPointerException e) {
            // do nothing 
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
            if (!socket.isClosed() && socket != null) {
                socket.close();
            }
            System.out.println("Client quit!");
        } catch (IOException ex) {
            System.out.println("Error closing: " + ex.getMessage());
        } catch (NullPointerException e) {
            System.out.println("Socket not open to close");
        }
    }

}
