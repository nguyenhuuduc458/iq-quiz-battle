package Server.BUS;

import Server.DAO.MemberDAO;
import utils.DTO.MemberDTO;

import java.util.Date;
import java.util.concurrent.ConcurrentHashMap;

public class MemberBUS {

    public static ConcurrentHashMap<String, MemberDTO> members;
    private MemberDAO memberDAO = new MemberDAO("tblmember", MemberDTO.class);

    public MemberBUS() {
        loadData();
    }

    public void loadData() {
        if (members == null) {
            members = new ConcurrentHashMap<>();
            members.putAll(memberDAO.getAll());
        } else {
            members.clear();
            members = new ConcurrentHashMap<>();
            members.putAll(memberDAO.getAll());
        }
    }

    public MemberDTO loginCheck(String username, String password) {
        System.out.println(members);
        for (String id : members.keySet()) {
            if (members.get(id).getUsername().equals(username)
                    && members.get(id).getPassword().equals(password)
                    && members.get(id).isActive()) {
                return members.get(id);
            }
        }
        return null;
    }

    public boolean addItem(MemberDTO member) {
        try {
            memberDAO.insert(member);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean updateItem(MemberDTO member) {
         try {
            memberDAO.update(member);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean deleteItem(String id) {
        try {
            memberDAO.delete(id);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    public ConcurrentHashMap<String, MemberDTO> getAll() {
        return members;
    }
}
