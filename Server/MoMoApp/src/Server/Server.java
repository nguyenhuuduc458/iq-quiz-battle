/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Server;

import Server.BUS.RuleBUS;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;


/**
 *
 * @author nguyen huu duc
 */
public class Server {
    
    public static volatile int ONLINE_USER;
    
    public void getOnlineUsersList() {
        new Thread(() -> {
            while(true) {
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException ex) {
                    Logger.getLogger(Server.class.getName()).log(Level.SEVERE, null, ex);
                }
//                System.out.println(ONLINE_USER);
                ONLINE_USER = ServerMsgProcessor.SESSION_POOL.size();
            }
        }).start();
    }
    
    
    public static void main(String[] args) throws IOException {
        ServerMsgProcessor msg = new ServerMsgProcessor();
        msg.start();
        new Server().getOnlineUsersList();
        
        
    }

 }
