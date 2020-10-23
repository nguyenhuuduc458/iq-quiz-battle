package Server.DAO;

import utils.DTO.MemberDTO;

public class MemberDAO extends BaseDAO<MemberDTO>{

    public MemberDAO(String tableName, Class<MemberDTO> clazz) {
        super(tableName, clazz);
    }

//    public ConcurrentHashMap<String, MemberDTO> getItems() {
//        ConcurrentHashMap<String, MemberDTO> members = new ConcurrentHashMap<>();
//        DatabaseManager database = new DatabaseManager();
//        try {
//            String query = "SELECT * FROM tblMEMBER";
//            ResultSet resultSet = database.executeQuery(query);
//            while (resultSet.next()) {
//                MemberDTO member = new MemberDTO();
//                member.setId(resultSet.getString(1));
//                member.setUsername(resultSet.getString(2));
//                member.setPassword(resultSet.getString(3));
//                member.setFirstname(resultSet.getString(4));
//                member.setLastname(resultSet.getString(5));
//                member.setSex(resultSet.getString(6));
//                member.setBirthday(resultSet.getString(7));
//                member.setIQpoint(resultSet.getInt(8));
//                member.setAccumulatePoint(resultSet.getInt(9));
//                member.setActive((Boolean.parseBoolean(resultSet.getString(10))));
//                members.put(member.getId(), member);
//            }
//        } catch (Exception e) {
//            System.out.println("Error when loading member list in database: ");
//        }
//        return members;
//    }
//
//    public boolean addItem(MemberDTO member) {
//        DatabaseManager database = new DatabaseManager();
//        try {
//            String query = "INSERT INTO tblmember VALUES(";
//            query += "'" + member.getId() + "',";
//            query += "'" + member.getUsername() + "',";
//            query += "'" + member.getPassword()+ "',";
//            query += "'" + member.getFirstname() + "',";
//            query += "'" + member.getLastname() + "',";
//            query += "'" + member.getSex() + "',";
//            query += "'" + member.getBirthday()+ "',";
//            query += "'" + member.getIQPoint()+ "',";
//            query += "'" + member.getAccumulatePoint() + "',";
//            query += "'" + member.isActive() + "')";
//            database.executeUpdate(query);
//            return true;
//        } catch (Exception e) {
//            System.out.println("Error when add new member in database: " + e.getMessage());
//        } finally {
//            try {
//                database.close();
//            } catch (Exception ex) {
//                Logger.getLogger(MemberDAO.class.getName()).log(Level.SEVERE, null, ex);
//            }
//        }
//        return false;
//    }
}
