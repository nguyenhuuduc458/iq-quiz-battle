package Server;

import Server.BUS.MatchBUS;
import Server.BUS.MatchResultBUS;
import Server.BUS.MemberBUS;
import Server.BUS.QuestionAndAnswerBUS;
import utils.DTO.MemberDTO;
import utils.Interfaces.Request;
import utils.Models.Account;
import utils.Models.ResponseModel;
import utils.Common.Email;
import utils.Common.StringExtension;
import utils.Env.Const;
import com.google.gson.Gson;
import com.sun.jmx.defaults.JmxProperties;
import utils.DTO.MatchDTO;

import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.joda.time.DateTime;
import utils.Common.CountDownTimer;
import utils.DTO.MatchResultDTO;
import utils.Interfaces.Job;

public class ServerMsgProcessor extends Thread {

    private static volatile ConcurrentHashMap<String, SessionProfile> SESSION_POOL = new ConcurrentHashMap<>();
    private static volatile ConcurrentHashMap<String, String> PAIR_MATCH = new ConcurrentHashMap<>();
    public static volatile ConcurrentLinkedQueue<String> PENDING_QUEUE = new ConcurrentLinkedQueue<>();
    private static volatile ConcurrentLinkedQueue<SessionProfile> UNDEFINED_QUEUE = new ConcurrentLinkedQueue<>();
    public static volatile boolean PAIRING = false;

    public ServerMsgProcessor() {
        MemberBUS service = new MemberBUS();

    }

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
     * get state of pending list
     *
     * @return state of pending list
     */
    static boolean isPendingEmpty() {
        return PENDING_QUEUE.size() == 0;
    }

    /**
     * send message to user in undefine queue
     *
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
     * Broadcast message to online user
     *
     * @param data
     * @param sessionProfile
     */
    public void broadcastMessageToOnlineUser(ResponseModel data, SessionProfile sessionProfile) {
        ExecutorService service = Executors.newCachedThreadPool();
        service.execute(() -> {
            for (String session : SESSION_POOL.keySet()) {
                if (SESSION_POOL.get(session).equals(sessionProfile)) {
                    sessionProfile.sendMessage(data);
                    System.out.println("Send message " + data.getType() + " to online user: " + SESSION_POOL.get(session).getMember().getFullName());
                }
            }
        });
        service.shutdown();
    }

    // broadcast message to competitor
    public void broadcastMessageToCompetitor(String competitorId, ResponseModel responseModel) {
        ExecutorService service = Executors.newCachedThreadPool();
        service.execute(() -> {
            SESSION_POOL.get(competitorId)
                    .getSessionProfile()
                    .sendMessage(responseModel);
            System.out.println("Câu hỏi đã được gửi cho đối thủ");
        });
        service.shutdown();
    }

    /**
     * Transit user from undefine to online user if userId != null and remove
     * otherwise
     *
     * @param memberId id of member
     * @param sessionProfile thread of this user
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
     * Transit user from online list to pending list before pairing
     *
     * @param data
     */
    public void transitOnlineUserToPending(String data) {
        new Thread(() -> {
            MemberDTO member = new Gson().fromJson(data, MemberDTO.class);
            System.out.println(member);
            for (String ssid : SESSION_POOL.keySet()) {
                if (SESSION_POOL.get(ssid).getMember().getId().equals(member.getId())) {
                    PENDING_QUEUE.add(ssid);
                    System.out.println("user:  " + member.getFullName() + " được add vào pending queue");
                }
            }
        }).start();
    }

    /**
     * pairing for player to join game
     */
    public void pairing() {
        System.out.println("ONLINE USER: " + SESSION_POOL.size());
        System.out.println("PENDING_QUEUE: " + PENDING_QUEUE.size());
//        CountDownTimer timer = new CountDownTimer();
//        DateTime now = timer.getAutomicTime();
//        DateTime deadline = timer.setStartCountDownAfter(1500);
//
//        // wait after 2 second in automic time before start timer to paring
//        System.out.println("Waiting client to start count down");
//        while (now.isBefore(deadline)) {
//            now = timer.getAutomicTime();
//        }

        System.out.println("Start count down in server side: " + Thread.currentThread());

//        //auto paring
//        timer.startWithAction(Const.WAIT_JOIN_INTERVAL, new Job() {
//
//            @Override
//            public boolean doDuringCountdown() {
//                if (PENDING_QUEUE.size() >= 2) {
//                    String player1 = PENDING_QUEUE.poll();
//                    String player2 = PENDING_QUEUE.poll();
//                    PAIR_MATCH.put(player1, player2);
//                    // gửi tin nhắn thông báo đối thủ cho hai người chơi
//                    broadcastMessageToOnlineUser(new ResponseModel(Request.PAIRING,
//                            true,
//                            new Gson().toJson(SESSION_POOL.get(player2).getMember())),
//                            SESSION_POOL.get(player1));
//                    broadcastMessageToOnlineUser(new ResponseModel(Request.PAIRING,
//                            true,
//                            new Gson().toJson(SESSION_POOL.get(player1).getMember())),
//                            SESSION_POOL.get(player2));
//                    String matchId = UUID.randomUUID().toString();
//
//                    //tạo mã trận đấu cho 2 người chơi
//                    setMatchId(player1, matchId);
//                    setMatchId(player2, matchId);
//                    return false;
//                }
//               return true;
//            }
//
//            @Override
//            public void doAfterCountdown() {
//                System.out.println("Stop count down in server side" + Thread.currentThread());
//                while (!isPendingEmpty()) {
//                    String playerId = PENDING_QUEUE.poll();
//                    ResponseModel responseModel = new ResponseModel(Request.PAIRING, false, "Không tìm được cặp chơi quay lại sau");
//                    broadcastMessageToOnlineUser(responseModel, SESSION_POOL.get(playerId));
//                }
//            }
//        });
        while (ServerMsgProcessor.PAIRING) {
            while (PENDING_QUEUE.size() >= 2) {
                String player1 = PENDING_QUEUE.poll();
                String player2 = PENDING_QUEUE.poll();
                PAIR_MATCH.put(player1, player2);
                // gửi tin nhắn thông báo đối thủ cho hai người chơi
                broadcastMessageToOnlineUser(new ResponseModel(Request.PAIRING,
                        true,
                        new Gson().toJson(SESSION_POOL.get(player2).getMember())),
                        SESSION_POOL.get(player1));
                
                broadcastMessageToOnlineUser(new ResponseModel(Request.PAIRING,
                        true,
                        new Gson().toJson(SESSION_POOL.get(player1).getMember())),
                        SESSION_POOL.get(player2));
                String matchId = UUID.randomUUID().toString();

                //tạo mã trận đấu cho 2 người chơi
                setMatchId(player1, matchId);
                setMatchId(player2, matchId);

                //truy cập dưới server lấy bộ câu hỏi cho người chơi
                final QuestionAndAnswerBUS service = new QuestionAndAnswerBUS();
                service.createSetOfQuestions();
                SESSION_POOL.get(player1)
                        .createSetOfQuestion(service.getSetOfQuestions());
                SESSION_POOL.get(player2)
                        .createSetOfQuestion(service.getSetOfQuestions());

                // cập nhật mã của đối thủ cho người choi
                updateCompetitorInfo(player1, player2);
                updateCompetitorInfo(player2, player1);
                break;
            }
            ServerMsgProcessor.PAIRING = false;
        }
    }

    public void updateCompetitorInfo(String userId, String competitorId) {
        ExecutorService service = Executors.newFixedThreadPool(2);
        service.execute(() -> {
            SESSION_POOL.get(userId)
                    .setCompetitor(competitorId);
        });
        service.shutdown();
    }

    public void playing() {

    }

    /**
     * create OTP and send to client
     *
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
     * successfully and false otherwise
     *
     * @param account : model account to contain username and password
     * @return ResponseModel with status is true if the user is logged in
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
     * add user in database
     *
     * @param data
     * @return
     */
    public ResponseModel handleRegister(String data) {
        Gson gson = new Gson();
        MemberDTO memberDTO = gson.fromJson(data, MemberDTO.class);
        MemberBUS service = new MemberBUS();

        if (memberDTO != null) {
            if (service.addItem(memberDTO)) {
                return new ResponseModel(Request.REGISTER, true, "Chúc mừng bạn đã đăng kí tài khoản thành công");
            } else {
                return new ResponseModel(Request.REGISTER, false, "Đăng kí tài khoản thất bại");
            }
        }
        return new ResponseModel(Request.REGISTER, false, "Tài khoản không chứa nội dung hợp lệ vui lòng đăng kí lại");
    }

    /**
     * update info of user
     *
     * @param data
     * @return
     */
    public ResponseModel handleUpdateInfo(String data) {
        MemberDTO member = new Gson().fromJson(data, MemberDTO.class);
        MemberBUS service = new MemberBUS();
        if (service.updateItem(member)) {
            return new ResponseModel(Request.UPDATE_INFO, true, "Cập nhật thông tin thành công");
        } else {
            return new ResponseModel(Request.UPDATE_INFO, false, "Cập nhật thông tin thất bại");
        }
    }

    // set match id for player
    public void setMatchId(String userId, String matchId) {
        ExecutorService service = Executors.newCachedThreadPool();
        service.execute(() -> {
            SESSION_POOL.get(userId)
                    .getSessionProfile()
                    .setMatchId(matchId);
        });
        service.shutdown();
    }

    // tải một bộ câu hỏi cho một trận đấu và cập nhật vào ss profile của user: function này có thẻ được thay thé
    public void loadSetOfQuestion(String matchId) {
//        ExecutorService executor = Executors.newFixedThreadPool(5);
//        executor.execute(() -> {
//            for (String key : SESSION_POOL.keySet()) {
//                if (SESSION_POOL.get(key).getResultDTO().getMatchId().equals(matchId)) {
//                    QuestionAndAnswerBUS service = new QuestionAndAnswerBUS();
//                    service.createSetOfQuestions();
//                    SessionProfile profile = SESSION_POOL.get(key).getSessionProfile();
//                    if (profile.setOfQuestions == null) {
//                        profile.setOfQuestions = new ConcurrentHashMap<>();
//                        profile.setOfQuestions.putAll(service.getSetOfQuestions());
//                    } else {
//                        profile.setOfQuestions.clear();
//                        profile.setOfQuestions.putAll(service.getSetOfQuestions());
//                    }
//                    System.out.println("Bộ câu hỏi được tải lên thành công");
//                    System.out.println("Số lượng câu hỏi là " + service.getSetOfQuestions().size());
//                }
//            }
//        });
//        executor.shutdown();
    }

    //tạo trận đấu và quả của trận đấu và lưu xuống csdl 
    public void saveMatchResult(String matchId) {
        List<MatchResultDTO> results = new ArrayList<>();
        int flag = 0; // duyệt danh sách khi flag nhỏ hơn 2 nếu flag > 2 break vì một trận đấu chỉ có hai kết quả
        for (String key : SESSION_POOL.keySet()) {
            if (SESSION_POOL.get(key).getResultDTO().getMatchId().equals(matchId)) {
                results.add(SESSION_POOL.get(key).getResultDTO());
                flag++;
            }
            if (flag == 2) {
                break;
            }
        }

        MatchBUS matchBUS = new MatchBUS();
        MatchResultBUS matchResultBUS = new MatchResultBUS();

        // tạo trận đấu
        DateTime end_date = new CountDownTimer().getAutomicTime();
        SimpleDateFormat format  = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
        MatchDTO match = new MatchDTO(matchId, "Đấu giao hữu", format.format(end_date));

        // lưu thông tin trận đấu vào csdl trước
        matchBUS.addItem(match);

        // sau đó lưu kết quả của trận đấu vào csdl 
        for (int i = 0; i < results.size(); i++) {
            matchResultBUS.addItem(results.get(i));
        }

    }

}
