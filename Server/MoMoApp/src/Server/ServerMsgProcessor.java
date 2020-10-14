package Server;

import Server.BUS.MemberBUS;
import utils.DTO.MemberDTO;
import utils.Interfaces.Request;
import utils.Models.Account;
import utils.Models.ResponseModel;
import utils.Common.Email;
import utils.Common.StringExtension;
import utils.Env.Const;
import com.google.gson.Gson;

import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ServerMsgProcessor extends Thread {

    private ConcurrentHashMap<String, SessionProfile> SESSION_POOL = new ConcurrentHashMap<>();
    private ConcurrentHashMap<String, String> PAIR_MATCH = new ConcurrentHashMap<>();
    private static ConcurrentLinkedQueue<String> PENDING_QUEUE = new ConcurrentLinkedQueue<>();
    private static ConcurrentLinkedQueue<SessionProfile> UNDEFINED_QUEUE = new ConcurrentLinkedQueue<>();

    /**
     * @Main listening and accept client when connect to server Create thread
     * for every client
     */
    @Override
    public void run() {
        try {
            // listening port
            System.out.println("==========Server side=========");
            InetAddress inetAddress = InetAddress.getLocalHost();
            ServerSocket serverSocket = new ServerSocket(Const.PORT);
            System.out.println("Server opened at: " + inetAddress.getHostAddress());
            System.out.println("Server start on port: " + serverSocket.getLocalPort());
            System.out.println("Waiting for client...");

            // accept connection
            while (true) {
                Socket socket = serverSocket.accept();
                System.out.println("Client " + socket.getRemoteSocketAddress() + " connected to server...");
                SessionProfile userThread = new SessionProfile(socket, this);
                UNDEFINED_QUEUE.offer(userThread);
                userThread.start();
            }

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * @return state of pending list
     */
    static boolean isPendingEmpty() {
        return PENDING_QUEUE.size() == 0;
    }

    /**
     * @param account : model account to contain username and password
     * @return ResponseModel with status is true if the user is logged in
     * successfully and false otherwise
     */
    public ResponseModel handleLogin(String account) {
        Account user = new Gson().fromJson(account, Account.class);
        MemberBUS service = new MemberBUS();
        MemberDTO member = service.loginCheck(user.getUsername(), user.getPassword());
        if (member != null) {
            return new ResponseModel(Request.LOGIN, true, new Gson().toJson(member));
        }
        return new ResponseModel(Request.LOGIN, false, null);
    }

    /**
     * send message to user
     * @param data to send for specific user
     * @param sessionProfile thread of this user
     */
    public void broadcast(ResponseModel data, SessionProfile sessionProfile) {
        for (SessionProfile session : UNDEFINED_QUEUE) {
            if (session == sessionProfile) {
                session.sendMessage(data);
            }
        }
    }

    /**
     * @param memberId id of member
     * @param sessionProfile thread of this user 
     * Transit user from undefine to online user if userId != null and remove otherwise
     */
    public void transitUndefineUser(String memberId, SessionProfile sessionProfile) {
        UNDEFINED_QUEUE.forEach(userThread -> {
            if (userThread == sessionProfile) {
                if (memberId != null) {
                    SESSION_POOL.put(memberId, userThread);
                }
                UNDEFINED_QUEUE.remove(userThread);
            }
        });
    }

    /**
     * create OTP and send to client
     * @param username
     * @return 
     */
    public ResponseModel handleSendOTP(String username) {
        ResponseModel responseModel;
        ExecutorService service = Executors.newSingleThreadExecutor();
        Future<ResponseModel> result = service.submit(() -> {
            char[] otpGenerate = StringExtension.generateOTP(4);
            Email email = new Email.Builder(Const.EMAIL_SENDER, username, Const.PASSWORD)
                    .setSubject("OTP verify")
                    .setContent(StringExtension.getOTPTemplate(username, otpGenerate))
                    .build();
            if (email.send()) {
                return new ResponseModel(Request.SEND_OTP, true, String.valueOf(otpGenerate));
            } else {
                return new ResponseModel(Request.SEND_OTP, false, null);
            }
        });
        try {
            responseModel = result.get();
            return responseModel;
        } catch (InterruptedException | ExecutionException ex) {
            System.out.println("Email không được gửi thành công vui lòng kiểm tra lại internet");
            return null;
        } 
    }

    /**
     * add user in database 
     * @param data
     * @return 
     */
    public ResponseModel handleRegister(String data) {
        Gson gson = new Gson();
        MemberDTO memberDTO = gson.fromJson(data, MemberDTO.class);
        MemberBUS service = new MemberBUS();
        if (memberDTO != null) {
            if( service.addItem(memberDTO) ) {
                return new ResponseModel(Request.REGISTER, true, "Chúc mừng bạn đã đăng kí tài khoản thành công");
            } else {
                return new ResponseModel(Request.REGISTER, false, "Đăng kí tài khoản thất bại");
            }
        }
        return new ResponseModel(Request.REGISTER, false, "Tài khoản không chứa nội dung hợp lệ vui lòng đăng kí lại");
    }
}
