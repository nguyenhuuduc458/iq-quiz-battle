/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Client;

import utils.DTO.MemberDTO;
import utils.Interfaces.HandleMessage;
import utils.Interfaces.Request;
import utils.Models.Account;
import utils.Models.RequestModel;
import utils.Models.ResponseModel;
import utils.Common.MD5;
import utils.Env.Const;
import client.Socket.ClientManager;
import com.google.gson.Gson;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.Scanner;

/**
 * @author nguyen huu duc
 */
public class Client {

    Scanner scanner = new Scanner(System.in);
    private String id;

    public void createClientSide() {
        
    }

}
