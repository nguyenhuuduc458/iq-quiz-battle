package Server.DAO;

import utils.DTO.MemberDTO;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;

public class MemberDAO {
    private DatabaseManager database = new DatabaseManager();

    public MemberDAO() {
    }

    public ConcurrentHashMap<String, MemberDTO> getItems() {
        ConcurrentHashMap<String, MemberDTO> members = new ConcurrentHashMap<>();
        try {
            String query = "SELECT * FROM tblMember";
            ResultSet resultSet = database.executeQuery(query);
            while(resultSet.next()) {
                MemberDTO member = new MemberDTO();
                member.setId(resultSet.getString(1));
                member.setUsername(resultSet.getString(2));
                member.setFirstname(resultSet.getString(3));
                member.setLastname(resultSet.getString(4));
                member.setSex(resultSet.getBoolean(5));
                member.setBirthday(resultSet.getDate(6));
                member.setPassword(resultSet.getString(7));
                member.setIdRole(resultSet.getInt(8));
                member.setIQpoint(resultSet.getInt(9));
                member.setActive(resultSet.getBoolean(10));
                member.setAccumulatePoint(resultSet.getInt(11));
                members.put(member.getId(),member);
            }
        } catch (Exception e) {
            System.out.println("Error when loading member list in database: " + e.getMessage());
        }
        return members;
    }
    
    public boolean addItem(MemberDTO member) {
        try {
            String query = "INSERT INTO tblMember VALUES(";
            query += "'" + member.getId() + "',";
            query += "'" + member.getUsername() + "',";
            query += "'" + member.getFirstname() + "',";
            query += "'" + member.getLastname() + "',";
            query += "'" + member.isSex() + "',";
            query += "'" + member.getBirthday()+ "',";
            query += "'" + member.getPassword() + "',";
            query += "'" + member.getIdRole() + "',";
            query += "'" + member.getIQpoint() + "',";
            query += "'" + member.isActive() + "',";
            query += "'" + member.getAccumulatePoint() + "',";
            database.executeQuery(query);
            return true;
        } catch(Exception e) {
            System.out.println("Error when add new member in database: " + e.getMessage());
        } finally {
            try {
                database.close();
            } catch (Exception ex) {
                Logger.getLogger(MemberDAO.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return false;
    }
}
