/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Server.DAO;

import utils.DTO.MatchResultDTO;

/**
 *
 * @author nguyen huu duc
 */
public class MatchResultDAO extends BaseDAO<MatchResultDTO>{

    public MatchResultDAO(String tableName, Class<MatchResultDTO> clazz) {
        super(tableName, clazz);
    }
   
    
}
