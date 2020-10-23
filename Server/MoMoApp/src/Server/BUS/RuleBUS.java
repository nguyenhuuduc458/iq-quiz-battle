/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Server.BUS;

import Server.DAO.RuleDAO;
import java.util.concurrent.ConcurrentHashMap;
import utils.DTO.RuleDTO;
import utils.Env.Const;

/**
 *
 * @author nguyen huu duc
 */
public class RuleBUS {

    enum rule {
        TIME_ANSWER,
        QUESTION_NUMBER,
        POINT_PLUS,
    }

    public static ConcurrentHashMap<String, RuleDTO> rules;
    private RuleDAO dao = new RuleDAO("tblrule", RuleDTO.class);

    public RuleBUS() {
        loadData();
    }

    public void loadData() {
        if (rules == null) {
            rules = new ConcurrentHashMap<>();
            rules.putAll(dao.getAll());
        } else {
            rules.clear();
            rules = new ConcurrentHashMap<>();
            rules.putAll(dao.getAll());
        }
    }

    public void updateRuleInFile() {
        rules.keySet().stream().forEach((key) -> {
            if (rules.get(key).getContent().equals(rule.QUESTION_NUMBER.toString())) {
                Const.QUESTION_NUMBER = rules.get(key).getValue();
            } else if (rules.get(key).getContent().equals(rule.POINT_PLUS.toString())) {
                Const.POINT_PLUS = rules.get(key).getValue();
            } else if (rules.get(key).getContent().equals(rule.TIME_ANSWER.toString())) {
                Const.TIME_ANSWER = rules.get(key).getValue();
            }
        });
    }

    public static void main(String[] args) {
        RuleBUS bus = new RuleBUS();
        bus.updateRuleInFile();
        System.out.println(Const.TIME_ANSWER);
        System.out.println(Const.QUESTION_NUMBER);
        System.out.println(Const.POINT_PLUS);
        
    }
}
