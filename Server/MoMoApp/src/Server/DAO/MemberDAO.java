package Server.DAO;

import Server.DTO.MemberDTO;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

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
            e.printStackTrace();
        }
        return members;
    }
}
