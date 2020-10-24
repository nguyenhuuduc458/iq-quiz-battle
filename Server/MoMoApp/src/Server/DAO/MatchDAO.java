/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Server.DAO;

import com.utils.DTO.MatchDTO;

/**
 *
 * @author nguyen huu duc
 */
public class MatchDAO extends BaseDAO<MatchDTO>{

    public MatchDAO(String tableName, Class<MatchDTO> clazz) {
        super(tableName, clazz);
    }
    
}
