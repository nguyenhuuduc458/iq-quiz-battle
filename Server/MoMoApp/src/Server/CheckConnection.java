/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Server;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author nguyen huu duc
 */
public class CheckConnection extends Thread {
    @Override
    public void run() {
        while (true) {
            for(String userId : ServerMsgProcessor.SESSION_POOL.keySet()){
                ServerMsgProcessor.SESSION_POOL
                        .get(userId)
                        .sendHeartBeat();
            }
            try {
                Thread.sleep(1000);
            } catch (InterruptedException ex) {
                Logger.getLogger(SessionProfile.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
}
