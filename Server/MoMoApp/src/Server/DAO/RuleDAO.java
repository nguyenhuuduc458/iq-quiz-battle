/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Server.DAO;

import utils.DTO.RuleDTO;

/**
 *
 * @author nguyen huu duc
 */
public class RuleDAO extends BaseDAO<RuleDTO> {

    public RuleDAO(String tableName, Class<RuleDTO> clazz) {
        super(tableName, clazz);
    }

    public boolean updateByContent(String content, int value) {
        DatabaseManager db = new DatabaseManager();
        try {
            String query = "UPDATE tblrule SET VALUE = '" + value + "'where content='" + content + "'";
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
