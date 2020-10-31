package utils.DTO;

public class MatchResultDTO {
    private String id;
    private String member_id;
    private String match_id;
    private int  total_point;
    private boolean result;

    public MatchResultDTO() {
    }

    public MatchResultDTO(String id, String member_id, String match_id, int  total_point, boolean result) {
        this.id = id;
        this.member_id = member_id;
        this.match_id = match_id;
        this.total_point = total_point;
        this.result = result;
    }

    public MatchResultDTO(String id, String member_id, String match_id) {
        this.id = id;
        this.member_id = member_id;
        this.match_id = match_id;
    }

   
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getMember_id() {
        return member_id;
    }

    public void setMember_id(String member_id) {
        this.member_id = member_id;
    }

    public String getMatch_id() {
        return match_id;
    }

    public void setMatch_id(String match_id) {
        this.match_id = match_id;
    }

    public int  getTotal_point() {
        return total_point;
    }

    public void setTotal_point(int  total_point) {
        this.total_point = total_point;
    }

    public boolean isResult() {
        return result;
    }

    public void setResult(boolean result) {
        this.result = result;
    }

  
    
}
