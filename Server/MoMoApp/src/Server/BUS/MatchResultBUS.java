/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Server.BUS;

import Server.DAO.MatchResultDAO;
import java.util.List;
import utils.DTO.MatchResultDTO;

/**
 *
 * @author nguyen huu duc
 */
public class MatchResultBUS {
    private MatchResultDAO dao = new MatchResultDAO("tblmatchresult", MatchResultDTO.class);
    public MatchResultBUS() {
        
    }
    public boolean addItem(MatchResultDTO resultDTO) {
        try {
            dao.insert(resultDTO);
            return true;
        } catch (Exception e) {
        }
        return false;
    }
    
    public List<MatchResultDTO> getList() {
        try {
           return  dao.getList();
        } catch (Exception e) {
            return null;
        }
    }
}
