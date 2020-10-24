/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Server.BUS;

import Server.DAO.MatchResultDAO;
import utils.DTO.MatchResultDTO;

/**
 *
 * @author nguyen huu duc
 */
public class MatchResultBUS {
    private MatchResultDAO dao = new MatchResultDAO("tblmatchresult", MatchResultDTO.class);
    public boolean addItem(MatchResultDTO resultDTO) {
        try {
            dao.insert(resultDTO);
            return true;
        } catch (Exception e) {
        }
        return false;
    }
}
