/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package client.GUI;

import Server.BUS.MemberBUS;
import static Server.BUS.MemberBUS.members;
import client.Socket.ClientManager;
import com.fatboyindustrial.gsonjodatime.Converters;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.Date;
import org.joda.time.DateTime;
import utils.Common.CountDownTimer;
import utils.DTO.MemberDTO;
import utils.Encrypt.TripleDES;
import utils.Interfaces.HandleMessage;
import utils.Interfaces.Request;
import utils.Models.RequestModel;
import utils.Models.ResponseModel;

/**
 *
 * @author nguyen huu duc
 */
public class Client {

    public void createClientSide() {
        ClientManager.getInstance().runClient(new HandleMessage() {

            @Override
            public void sendMessage(BufferedWriter send, String message) throws IOException {
                MemberDTO memberDTO = new MemberDTO("d6bc63e7-80a4-4a4f-a321-78c6b79f89ff",
                "nguyenhuuduc225@gmail.com",
                "Lê ",
                "Việt Hoàng",
                "Nam",
                "00000",
                "e10adc3949ba59abbe56e057f20f883e");
                RequestModel rq = new RequestModel(Request.PAIRING, new Gson().toJson(memberDTO));
                String encryptData = new TripleDES().encrypt(new Gson().toJson(rq));
                send.write(encryptData);
                send.newLine();
                send.flush();
            }

            @Override
            public void receiveMessage(BufferedReader receive) throws IOException {
                String decryptData = new TripleDES().decrypt(receive.readLine());
                ResponseModel response = new Gson().fromJson(decryptData, ResponseModel.class);
                if (decryptData != null) {
                    if (response.getType().equals(Request.DEADLINE_TIME)) {
                        Gson gsonDeserialize = new CountDownTimer().getGsonSerializeDateTime();
                        DateTime deadline = gsonDeserialize.fromJson(response.getData(), DateTime.class);
                        DateTime now = new CountDownTimer().getAutomicTime();
                        System.out.println("Waiting countdown");
                        while (now.isBefore(deadline)) {
                            now = new CountDownTimer().getAutomicTime();
                        }
                        System.out.println("Start countdown");
                    } else {
                        System.out.println(response.getData());
                    }

                }

            }

            @Override
            public void executeAction(BufferedWriter send, BufferedReader receive) {
                try {
                    sendMessage(send, null);
                    while (true) {
                        receiveMessage(receive);
                    }
                } catch (Exception e) {
                }
            }
        });
    }

    public static void main(String[] args) {
        MemberBUS service = new MemberBUS();
        new Client().createClientSide();

    }
}
