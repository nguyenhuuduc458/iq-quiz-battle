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
import java.awt.event.ActionEvent;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.swing.AbstractAction;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.Timer;
import org.joda.time.DateTime;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;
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

    public static ConcurrentHashMap<String, String> tam = new ConcurrentHashMap<String, String>();

//    public void createClientSide() {
//        ClientManager.getInstance().runClient(new HandleMessage() {
//
//            @Override
//            public void sendMessage(BufferedWriter send, String message) throws IOException {
//                MemberDTO memberDTO = new MemberDTO("d6bc63e7-80a4-4a4f-a321-78c6b79f89ff",
//                        "nguyenhuuduc225@gmail.com",
//                        "Lê ",
//                        "Việt Hoàng",
//                        "Nam",
//                        "00000",
//                        "e10adc3949ba59abbe56e057f20f883e");
//                RequestModel rq = new RequestModel(Request.PAIRING, new Gson().toJson(memberDTO));
//                String encryptData = new TripleDES().encrypt(new Gson().toJson(rq));
//                send.write(encryptData);
//                send.newLine();
//                send.flush();
//            }
//
//            @Override
//            public void receiveMessage(BufferedReader receive) throws IOException {
//                String decryptData = new TripleDES().decrypt(receive.readLine());
//                ResponseModel response = new Gson().fromJson(decryptData, ResponseModel.class);
//                if (decryptData != null) {
//                    if (response.getType().equals(Request.DEADLINE_TIME)) {
//                        Gson gsonDeserialize = new CountDownTimer().getGsonSerializeDateTime();
//                        DateTime deadline = gsonDeserialize.fromJson(response.getData(), DateTime.class);
//                        DateTime now = new CountDownTimer().getAutomicTime();
//                        System.out.println("Waiting countdown");
//                        while (now.isBefore(deadline)) {
//                            now = new CountDownTimer().getAutomicTime();
//                        }
//                        System.out.println("Start countdown");
//                    } else {
//                        System.out.println(response.getData());
//                    }
//
//                }
//
//            }
//
//            @Override
//            public void executeAction(BufferedWriter send, BufferedReader receive) {
//                try {
//                    sendMessage(send, null);
//                    while (true) {
//                        receiveMessage(receive);
//                    }
//                } catch (Exception e) {
//                }
//            }
//        });
//    }

    public static void main(String[] args) throws ParseException {
//        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
//        try {
//            sdf.setLenient(true);
//            System.out.println(sdf.parse("2012/12/15"));
//        } catch (ParseException e) {
//            e.printStackTrace();
//        }
//         String sDate1="2020-10-18";  
//         String []array = sDate1.split("-");
//         String standard = array[2] + "/" + array[1] + "/" + array[0];
//         SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
//         Date date = df.parse(standard);
//         System.out.println(date);

//        List<String> tam2 = new ArrayList<String>();
        tam.put("1", "1");
        tam.put("2", "2");
        tam.put("3", "3");
        tam.put("4", "4");
        tam.put("5", "5");
//        System.out.println(tam.values());
//        tam2.addAll(tam.values());
//        System.out.println(tam2);
//        System.out.println((new ArrayList<String>(tam.values())).get(4));
//        String map = tam.keySet().stream().findFirst().get();
//        System.out.println(map);
//        System.out.println(tam.values().toArray()[0]);
//        tam.remove(map);
//        System.out.println(tam.toString());
//        int a = Integer.parseInt("09");
//        int b = a * 1000;
//        System.out.println(b);
        System.out.println(new Client().getItemInPosition(2));

    }

    public String getItemInPosition(int pos) {
        int flag = 0;
        for (String key : Client.tam.keySet() ) {
            if(flag == pos) {
                return key;
            } else {
                flag++;
            }
        }
        return null;
    }
}
