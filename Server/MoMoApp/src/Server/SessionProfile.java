package Server;

import utils.DTO.MemberDTO;
import utils.Interfaces.Request;
import utils.Models.RequestModel;
import utils.Models.ResponseModel;
import utils.Encrypt.TripleDES;
import com.google.gson.Gson;

import java.io.*;
import java.net.Socket;

public class SessionProfile extends Thread {
    private MemberDTO member;
    private Socket socket;
    private BufferedReader receive;
    private BufferedWriter send;
    private ServerMsgProcessor serverProcessor;
    private int point = 0;
    private boolean exit = false;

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
        new Thread(() -> {
            Gson gson = new Gson();
            RequestModel requestModel = gson.fromJson(request, RequestModel.class);
            ResponseModel responseModel;
            if (requestModel.getType().equals(Request.LOGIN)) {
                responseModel= serverProcessor.handleLogin(requestModel.getData());
                updateInfo(responseModel);
                serverProcessor.broadcast(responseModel, getSessionProfile());
                serverProcessor.transitUndefineUser(getMember() == null ? null : getMember().getId(), getSessionProfile());
            } 
            else if (requestModel.getType().equals(Request.SEND_OTP)) {
                responseModel = serverProcessor.handleSendOTP(requestModel.getData());
                serverProcessor.broadcast(responseModel, getSessionProfile()); 
                serverProcessor.transitUndefineUser(null,getSessionProfile());
            }
            else if (requestModel.getType().equals(Request.REGISTER)) {
                responseModel = serverProcessor.handleRegister(requestModel.getData());
                serverProcessor.broadcast(responseModel, getSessionProfile());
                serverProcessor.transitUndefineUser(null, getSessionProfile());
            }
        }).start();
    }

    public void sendMessage(ResponseModel responseModel) {
        Gson gson = new Gson();
        // encypt data to send to client
        String data = new TripleDES().encrypt(gson.toJson(responseModel));
        try {
            send.write(data);
            send.newLine();
            send.flush();
        } catch (IOException e) {
            System.err.println("Error when sending message to server: " + e.getMessage());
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
            if (send != null)
                send.close();
            if (receive != null)
                receive.close();
            if (!socket.isClosed())
                socket.close();
            System.out.println("Client " + socket.getRemoteSocketAddress() + " disconnect from server...");
        } catch (IOException ex) {
            System.out.println("Error closing: " + ex.getMessage());
        }
    }
}
