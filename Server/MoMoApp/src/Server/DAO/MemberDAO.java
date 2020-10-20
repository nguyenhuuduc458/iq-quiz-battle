package Server.DAO;

import utils.DTO.MemberDTO;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;

public class MemberDAO {

    public MemberDAO() {
    }

    public ConcurrentHashMap<String, MemberDTO> getItems() {
        ConcurrentHashMap<String, MemberDTO> members = new ConcurrentHashMap<>();
        DatabaseManager database = new DatabaseManager();
        try {
            String query = "SELECT * FROM tblMEMBER";
            ResultSet resultSet = database.executeQuery(query);
            while (resultSet.next()) {
                MemberDTO member = new MemberDTO();
                member.setId(resultSet.getString(1));
                member.setUsername(resultSet.getString(2));
                member.setFirstname(resultSet.getString(3));
                member.setLastname(resultSet.getString(4));
                member.setSex(resultSet.getString(5));
                member.setBirthdate(resultSet.getString(6));
                member.setPassword(resultSet.getString(7));
                member.setIdRole(resultSet.getInt(8));
                member.setIQpoint(resultSet.getInt(9));
                member.setActive((Boolean.parseBoolean(resultSet.getString(10))));
                member.setAccumulatePoint(resultSet.getInt(11));
                members.put(member.getId(), member);
            }
        } catch (Exception e) {
            System.out.println("Error when loading member list in database: ");
        }
        return members;
    }

    public boolean addItem(MemberDTO member) {
        DatabaseManager database = new DatabaseManager();
        try {
            String query = "INSERT INTO tblmember VALUES(";
            query += "'" + member.getId() + "',";
            query += "'" + member.getUsername() + "',";
            query += "'" + member.getFirstname() + "',";
            query += "'" + member.getLastname() + "',";
            query += "'" + member.getSex() + "',";
            query += "'" + member.getBirthdate() + "',";
            query += "'" + member.getPassword() + "',";
            query += "'" + member.getIdRole() + "',";
            query += "'" + member.getIQpoint() + "',";
            query += "'" + member.isActive() + "',";
            query += "'" + member.getAccumulatePoint() + "')";
            database.executeUpdate(query);
            return true;
        } catch (Exception e) {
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
