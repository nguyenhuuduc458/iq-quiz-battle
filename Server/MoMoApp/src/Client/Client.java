/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Client;

import Server.DTO.MemberDTO;
import Server.Interface.HandleMessage;
import Server.Interface.Request;
import Server.Models.Account;
import Server.Models.RequestModel;
import Server.Models.ResponseModel;
import Utils.Common.MD5;
import Utils.Env.Const;
import Utils.Socket.ClientManager;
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
        new Thread(() -> {
            ClientManager client = new ClientManager(Const.HOSTNAME, Const.PORT);
            client.runClient(new HandleMessage() {
                @Override
                public void sendMessage(BufferedWriter send, String message) throws IOException {
                    send.write(message);
                    send.newLine();
                    send.flush();
                }

                @Override
                public void receiveMessage(BufferedReader receive) throws IOException {
                    ResponseModel responseModel = new Gson().fromJson(receive.readLine(), ResponseModel.class);
                    if (responseModel.getType().equals(Request.LOGIN)) {
                        MemberDTO member = new Gson().fromJson(responseModel.getData(), MemberDTO.class);
                        if (member != null) {
                            System.out.println("Đăng nhập thành công");
                            id = member.getId();
                        } else {
                            System.out.println("Đăng nhập thất bại");
                        }
                    }
                }

                @Override
                public void executeAction(BufferedWriter send, BufferedReader receive) {
                    try {
                        sendMessage(send, new Gson().toJson(requestLogin()));
                        receiveMessage(receive);
                    } catch (IOException e) {
                        System.out.println("Error when connect to server: " + e.getMessage());
                    }
                }
            });
        }).start();
    }

    public RequestModel requestLogin() {
        System.out.println("Enter username: ");
        String username = scanner.nextLine();
        System.out.println("Enter passwords:");
        String password = scanner.nextLine();

        // using md5 library to hash password
        Gson gson = new Gson();
        Account account = new Account(username, new MD5().getHashString(password));
        return new RequestModel(Request.LOGIN, gson.toJson(account));
    }

    public static void main(String[] args) {
//        Email email = new Email.Builder(Const.EMAIL_SENDER, "pmhien2703@gmail.com",Const.PASSWORD)
//        .setSubject("OTP verify")
//        .setContent(StringExtension.getOTPTemplate("Mac Vi Hao", StringExtension.generateOTP(4)))
//                .build();
//        email.send();

        new Client().createClientSide();
    }
}
