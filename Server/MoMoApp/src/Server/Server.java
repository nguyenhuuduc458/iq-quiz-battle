/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Server;

//import com.sun.org.slf4j.internal.Logger;
//import com.sun.org.slf4j.internal.LoggerFactory;

import java.io.IOException;


/**
 *
 * @author nguyen huu duc
 */
public class Server {
//    private static final Logger logger = LoggerFactory.getLogger(Server.class);
    public static void main(String[] args) throws IOException {
        new ServerMsgProcessor().start();
    }
 }
