/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Server;

import Server.BUS.RuleBUS;
import java.io.IOException;


/**
 *
 * @author nguyen huu duc
 */
public class Server {

    public static void main(String[] args) throws IOException {
        new ServerMsgProcessor().start();
        new Server().init();
    }
    
    public void init() {
        new RuleBUS().updateRuleInFile();
    }
 }
