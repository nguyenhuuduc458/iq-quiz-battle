package Server.BUS;

import Server.DAO.MemberDAO;
import utils.DTO.MemberDTO;

import java.util.Date;
import java.util.concurrent.ConcurrentHashMap;

public class MemberBUS {
    public static ConcurrentHashMap<String, MemberDTO> members;
    private MemberDAO memberDAO = new MemberDAO();

    public MemberBUS() {
        loadData();
    }

    public void loadData() {
        if (members == null) {
            members = new ConcurrentHashMap<>();
            members.putAll(memberDAO.getItems());
        } else {
            members.clear();
            members = new ConcurrentHashMap<>();
            members.putAll(memberDAO.getItems());
        }
//        members = new ConcurrentHashMap<>();
//        members.put("3298d825-f99c-44fc-860a-f58d8a7ff841", new MemberDTO("3298d825-f99c-44fc-860a-f58d8a7ff841",
//                "nguyenhuuduc458@gmail.com",
//                "Nguyễn",
//                "Hữu Đức",
//                "Nam",
//                "00000",
//                "e10adc3949ba59abbe56e057f20f883e".toLowerCase()));
//        members.put("d6bc63e7-80a4-4a4f-a321-78c6b79f89ff", new MemberDTO("d6bc63e7-80a4-4a4f-a321-78c6b79f89ff",
//                "nguyenhuuduc225@gmail.com",
//                "Lê ",
//                "Việt Hoàng",
//                "Nam",
//                "00000",
//                "e10adc3949ba59abbe56e057f20f883e".toLowerCase()));
    }

    public MemberDTO loginCheck(String username, String password) {
        System.out.println(members);
        for (String id: members.keySet()) {
            if (members.get(id).getUsername().equals(username) 
                    && members.get(id).getPassword().equals(password)
                    && members.get(id).isActive()) {
                return members.get(id);
            }
        }
        return null;
    }
    
    public boolean addItem(MemberDTO member) {
        return memberDAO.addItem(member);
    }
    
    public ConcurrentHashMap<String, MemberDTO> getAll(){
        return members;
    }
}
