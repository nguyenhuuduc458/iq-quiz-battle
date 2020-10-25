/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Server.BUS;

import Server.DAO.AnswerDAO;
import Server.DAO.QuestionDAO;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import utils.DTO.AnswerDTO;
import utils.DTO.QuestionDTO;
import utils.Env.Const;

/**
 *
 * @author nguyen huu duc
 */
public class QuestionAndAnswerBUS {

    private List<QuestionDTO> questions = new ArrayList<>();
    private List<AnswerDTO> answers = new ArrayList<>();
    private LinkedHashMap<QuestionDTO, List<AnswerDTO>> setOfQuestions = new LinkedHashMap<>();

    private QuestionDAO questionDAO = new QuestionDAO("tblquestion", QuestionDTO.class);
    private AnswerDAO answerDAO = new AnswerDAO("tblanswer", AnswerDTO.class);

    public QuestionAndAnswerBUS() {
        loadData();
    }

    private void loadData() {
        if (questions.isEmpty() && answers.isEmpty()) {
            questions.addAll(questionDAO.getAll().values());
            answers.addAll(answerDAO.getAll().values());
        } else {
            questions.clear();
            answers.clear();
            questions.addAll(questionDAO.getAll().values());
            answers.addAll(answerDAO.getAll().values());
        }
    }

    public void createSetOfQuestions() {
        // đảo thứ tự câu hỏi 
        Collections.shuffle(questions);
        for (int i = 1; i <= Const.QUESTION_NUMBER; i++) {
            setOfQuestions.put(questions.get(i), getAnswersOfQuestion(questions.get(i).getId()));
        }
    }

    public LinkedHashMap<QuestionDTO, List<AnswerDTO>> getSetOfQuestions() {
//        for (QuestionDTO key : setOfQuestions.keySet()) {
//            System.out.println(key.getContent());
//            System.out.println("Answer 1: " + setOfQuestions.get(key).get(0).getContent() + " status: " + setOfQuestions.get(key).get(0).isIsTrue());
//            System.out.println("Answer 2: " + setOfQuestions.get(key).get(1).getContent() + " status: " + setOfQuestions.get(key).get(1).isIsTrue());
//            System.out.println("Answer 3: " + setOfQuestions.get(key).get(2).getContent() + " status: " + setOfQuestions.get(key).get(2).isIsTrue());
//            System.out.println("Answer 4: " + setOfQuestions.get(key).get(3).getContent() + " status: " + setOfQuestions.get(key).get(3).isIsTrue());
//        }
        return setOfQuestions;
    }

    public List<AnswerDTO> getAnswersOfQuestion(String questionId) {
        List<AnswerDTO> aw = new ArrayList<>();
        for (int i = 0; i < answers.size(); i++) {
            if (questionId.equals(answers.get(i).getQuestionId())) {
                aw.add(answers.get(i));
            }
        }
        // đảo thứ tự câu trả lời 
        Collections.shuffle(aw);
        return aw;
    }

}
