package com.utils.DTO;

public class MatchDTO {
    private String id;
    private String matchName;

    public MatchDTO() {
    }

    public MatchDTO(String id, String matchName) {
        this.id = id;
        this.matchName = matchName;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getMatchName() {
        return matchName;
    }

    public void setMatchName(String matchName) {
        this.matchName = matchName;
    }

}
