package Server;

import utils.DTO.MemberDTO;
import utils.Interfaces.Request;
import utils.Models.RequestModel;
import utils.Models.ResponseModel;
import utils.Encrypt.TripleDES;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.*;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import utils.Common.CountDownTimer;
import utils.DTO.AnswerDTO;
import utils.DTO.MatchResultDTO;
import utils.DTO.QuestionDTO;
import utils.Models.QuestionModel;

public class SessionProfile extends Thread {

    private MemberDTO member;
    private Socket socket;
    private BufferedReader receive;
    private BufferedWriter send;
    private ServerMsgProcessor serverProcessor;

    private boolean exit = false;
    private static LinkedHashMap<QuestionDTO, List<AnswerDTO>> setOfQuestions;// bộ câu hỏi cho một lượt chơi
    private String competitor; // id của đối thủ

    // khởi tạo kết quả trận đấu cho user
    private MatchResultDTO resultDTO;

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
          
            // khởi tạo trước kết quả trận đấu cho user
            while (true) {
                try {
                    // encrypt data receive from client
                    System.out.println("Trước khi nhận request từ client");
                    String encryptData = receive.readLine();
                    System.out.println("Sau khi nhận request từ client");
                    // decrypt data 
                    String decryptData = new TripleDES().decrypt(encryptData);
                    RequestModel rq = gson.fromJson(decryptData, RequestModel.class);

                    if (rq.getType().equals(Request.PAIRING)) {
                        serverProcessor.transitOnlineUserToPending(rq.getData()); // data: memberDTO;
//                        Gson gsonSerialize = new CountDownTimer().getGsonSerializeDateTime();
//                        ResponseModel data = new ResponseModel(Request.DEADLINE_TIME,
//                                true,
//                                gsonSerialize.toJson(new CountDownTimer().setStartCountDownAfter(2000)));
//                        serverProcessor.broadcastMessageToOnlineUser(data, getSessionProfile());
                        ServerMsgProcessor.PAIRING = true;
                        serverProcessor.pairing();

                    } else if (rq.getType().equals(Request.STOP_PAIRING)) {
                        ServerMsgProcessor.PENDING_QUEUE.remove(rq.getData());
                        ServerMsgProcessor.PAIRING = false;
                        System.out.println("User: " + rq.getData() + " được remove khỏi pending queue");

                    } else if (rq.getType().equals(Request.LOAD_QUESTION)) {
                        int questionPosition = Integer.parseInt(rq.getData());
                        sendMessage(new ResponseModel(Request.LOAD_QUESTION,
                                true,
                                new Gson().toJson(loadNewQuestion(questionPosition))));
//                        handleMatch(rq);
                    } else if (rq.getType().equals(Request.ANSWER)) {
                        // chuyển câu trả lời cho đối thủ
                        serverProcessor.broadcastMessageToCompetitor(competitor, new ResponseModel(Request.ANSWER, true, rq.getData()));

                    } else if (rq.getType().equals(Request.QUIT)) {
                        int point = new Gson().fromJson(rq.getData(), new TypeToken<Integer>() {
                        }.getType());
                        resultDTO.setTotalPoint(point);
                        //serverProcessor.saveMatchResult(resultDTO.getMatchId());// lưu giữ lại kết quả của trận đấu

                    } else if (rq.getType().equals(Request.UPDATE_INFO)) {
                        setNewInfo(rq.getData());
                        ResponseModel data = serverProcessor.handleUpdateInfo(rq.getData());
                        serverProcessor.broadcastMessageToOnlineUser(data, getSessionProfile());

                    } else if (rq.getType().equals(Request.LOGOUT)) {
//                        removeOnlineUser();
                        break;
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
            if (socket.isConnected()) {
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

    public SessionProfile getSessionProfile() {
        return this;
    }

    public MatchResultDTO getResultDTO() {
        return resultDTO;
    }

    // cập nhật mã cho trận đấu
    public void setMatchId(String id) {
        if (resultDTO == null) {
            resultDTO = new MatchResultDTO(UUID.randomUUID().toString(), member.getId());
        }
        resultDTO.setMatchId(id);
    }

    // lưu giữ lại id của đối thủ
    public void setCompetitor(String id) {
        this.competitor = id;
    }

    // tải từng câu hỏi lên cho người chơi
    public QuestionModel loadNewQuestion(int position) {
        System.out.println("Load question số " + position + " trong luồng của user" + member.getFullName());
        try {
            int flag = 0;
            for (QuestionDTO question : setOfQuestions.keySet()) {
                if (flag == position) {
//                    System.out.println("Câu hỏi ở vị trí số: " + flag);
                    List<AnswerDTO> answers = setOfQuestions.get(question);
                    QuestionModel model = new QuestionModel();
//                    System.out.println("Session Profile load new question: " + question.getContent() + " in thread of user " + member.getFullName());
                    model.setQuestion(question);
                    model.setAnswer(answers);
                    model.findRighAnswer();
                    return model;
                } else {
                    flag++;
                }
            }
        } catch (NullPointerException e) {

        } catch (Exception e) {

        }
        return null;
    }

    public void createSetOfQuestion(LinkedHashMap<QuestionDTO, List<AnswerDTO>> setOfQuestions) {
        System.out.println("============ Bộ câu hỏi trong luồng của user: " + member.getFullName() + " ==============");
        this.setOfQuestions = setOfQuestions;
        for (QuestionDTO key : setOfQuestions.keySet()) {
            System.out.println(key.getContent());
            System.out.println("Answer 1: " + setOfQuestions.get(key).get(0).getContent() + " status: " + setOfQuestions.get(key).get(0).isIsTrue());
            System.out.println("Answer 2: " + setOfQuestions.get(key).get(1).getContent() + " status: " + setOfQuestions.get(key).get(1).isIsTrue());
            System.out.println("Answer 3: " + setOfQuestions.get(key).get(2).getContent() + " status: " + setOfQuestions.get(key).get(2).isIsTrue());
            System.out.println("Answer 4: " + setOfQuestions.get(key).get(3).getContent() + " status: " + setOfQuestions.get(key).get(3).isIsTrue());
        }
    }

    // nhận câu trả lời của người chơi và chuyển cho đối thủ
//    public void handleMatch(RequestModel rq) throws IOException {
//        while (true) {
//            // encrypt data receive from client
////            String encryptData = receive.readLine();
////
////            // decrypt data 
////            String decryptData = new TripleDES().decrypt(encryptData);
////            Gson parser = new Gson();
////            RequestModel rq = parser.fromJson(decryptData, RequestModel.class);
//            if (rq.getType().equals(Request.ANSWER)) {
//                // chuyển câu trả lời cho đối thủ
//                serverProcessor.broadcastMessageToCompetitor(competitor, new ResponseModel(Request.ANSWER, true, rq.getData()));
//            } else if (rq.getType().equals(Request.LOAD_QUESTION)) {
//                int questionPosition = Integer.parseInt(rq.getData());
//                sendMessage(new ResponseModel(Request.LOAD_QUESTION,
//                        true,
//                        new Gson().toJson(loadNewQuestion(question))));
//            } else if (rq.getType().equals(Request.QUIT)) {
//                int point = new Gson().fromJson(rq.getData(), new TypeToken<Integer>() {
//                }.getType());
//                resultDTO.setTotalPoint(point);
//                //serverProcessor.saveMatchResult(resultDTO.getMatchId());// lưu giữ lại kết quả của trận đấu
//                break;
//            }
//        }
//    }

    /**
     * Update Info of undefine_user when login successfully;
     */
    public void updateInfo(ResponseModel responseModel) {
        if (responseModel.getData() != null) {
            setMember(new Gson().fromJson(responseModel.getData(), MemberDTO.class));
        }
    }

    // cập nhật lại thông tin người dùng khi người dùng thay đổi thông tin 
    public void setNewInfo(String data) {
        MemberDTO member = new Gson().fromJson(data, MemberDTO.class);
        if (this.member != null) {
            this.member = null;
            this.member = member;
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
