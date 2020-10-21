package Server;

import utils.DTO.MemberDTO;
import utils.Interfaces.Request;
import utils.Models.RequestModel;
import utils.Models.ResponseModel;
import utils.Encrypt.TripleDES;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.*;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.joda.time.DateTime;
import utils.Common.CountDownTimer;
import utils.Models.Account;

public class SessionProfile extends Thread {

    private MemberDTO member;
    private Socket socket;
    private BufferedReader receive;
    private BufferedWriter send;
    private ServerMsgProcessor serverProcessor;

    private int point = 0;
    private boolean exit = false;
    private boolean timeUpWaiting = false;
    private String competitor = "";

    public SessionProfile(Socket socket, ServerMsgProcessor serverProcessor) {
        this.socket = socket;
        this.serverProcessor = serverProcessor;
    }

    /**
     * execute thread for this user
     */
    @Override
    public void run() {
        super.run();
        try {
            socket.setKeepAlive(true);
            receive = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            send = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
            // encrypt data receive from client
            String encryptData = receive.readLine();

            // decrypt data 
            String decryptData = new TripleDES().decrypt(encryptData);

            dispatcher(decryptData);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * @param request: handle type of request receive from client
     */
    public void dispatcher(String request) {
        Gson gson = new Gson();
        RequestModel requestModel = gson.fromJson(request, RequestModel.class);
        ResponseModel responseModel;
        if (requestModel.getType().equals(Request.LOGIN)) {
            System.out.println(requestModel.getData());
            responseModel = serverProcessor.handleLogin(requestModel.getData());
            updateInfo(responseModel);
            serverProcessor.broadcast(responseModel, getSessionProfile());
            serverProcessor.transitUndefineUser(getMember() == null ? null : getMember().getId(), getSessionProfile());
            while (true) {
                try {
                    System.out.println("Before receive");
                    // encrypt data receive from client
                    String encryptData = receive.readLine();

                    System.out.println("after receive");
                    // decrypt data 
                    String decryptData = new TripleDES().decrypt(encryptData);
                    Gson parser = new Gson();
                    RequestModel rq = gson.fromJson(decryptData, RequestModel.class);
                    if (rq.getType().equals(Request.PAIRING)) {
                        serverProcessor.transitOnlineUserToPending(rq.getData()); // data: memberDTO;
                        Gson gsonSerialize = new CountDownTimer().getGsonSerializeDateTime();
                        ResponseModel response = new ResponseModel(Request.DEADLINE_TIME,
                                true,
                                gsonSerialize.toJson(new CountDownTimer().setStartCountDownAfter(2000)));
                        serverProcessor.broadcastMessageToOnlineUser(response, getSessionProfile());
                        serverProcessor.pairing();
                    } else if (rq.getType().equals(Request.PLAY)) {
                        
                    }

                } catch (IOException e) {

                } catch (NullPointerException e) {

                } catch (UnknownError e) {

                }
            }
        } else if (requestModel.getType().equals(Request.SEND_OTP)) {
            responseModel = serverProcessor.handleSendOTP(requestModel.getData());
            serverProcessor.broadcast(responseModel, getSessionProfile());
            serverProcessor.transitUndefineUser(null, getSessionProfile());

        } else if (requestModel.getType().equals(Request.REGISTER)) {
            responseModel = serverProcessor.handleRegister(requestModel.getData());
            serverProcessor.broadcast(responseModel, getSessionProfile());
            serverProcessor.transitUndefineUser(null, getSessionProfile());
        }

    }

    public void sendMessage(ResponseModel responseModel) {
        Gson gson = new Gson();
        // encypt data to send to client
        String data = new TripleDES().encrypt(gson.toJson(responseModel));
        try {
            if(socket.isConnected()) {
                send.write(data);
                send.newLine();
                send.flush();
            } else {
                System.out.println("Không kết nối được với client" + getMember().getFullName());
            }
        } catch (IOException e) {
            System.err.println("Error when sending message to client: " + e.getMessage());
        }
    }

    public Socket getSocket() {
        return this.socket;
    }

    public void setMember(MemberDTO member) {
        this.member = member;
    }

    public MemberDTO getMember() {
        return member;
    }

    public void exit() {
        if (exit) {
            closeConnection();
        }
    }

    public boolean isExit() {
        return exit;
    }

    public void setExit(boolean exit) {
        this.exit = exit;
    }

    public SessionProfile getSessionProfile() {
        return this;
    }

    /**
     * Update Info of undefine_user when login successfully;
     */
    public void updateInfo(ResponseModel responseModel) {
        if (responseModel.getData() != null) {
            setMember(new Gson().fromJson(responseModel.getData(), MemberDTO.class));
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
            System.out.println("Client " + socket.getRemoteSocketAddress() + " disconnect from server...");
        } catch (IOException ex) {
            System.out.println("Error closing: " + ex.getMessage());
        } catch (NullPointerException e) {
            // do nothing
        }
    }
}
