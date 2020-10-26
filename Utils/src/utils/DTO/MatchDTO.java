package utils.DTO;

public class MatchDTO {
    private String id;
    private String match_name;
    private String end_date;

    public MatchDTO() {
    }

    public MatchDTO(String id, String match_name, String end_date) {
        this.id = id;
        this.match_name = match_name;
        this.end_date = end_date;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getMatch_name() {
        return match_name;
    }

    public void setMatch_name(String match_name) {
        this.match_name = match_name;
    }

    public String getEnd_date() {
        return end_date;
    }

    public void setEnd_date(String end_date) {
        this.end_date = end_date;
    }
    
}
