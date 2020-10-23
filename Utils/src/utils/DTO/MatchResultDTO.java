package utils.DTO;

public class MatchResultDTO {
    private String resultId;
    private String memberId;
    private double totalPoint;
    private boolean result;
    private String matchId;

    public MatchResultDTO() {
    }

    public MatchResultDTO(String resultId, String memberId) {
        this.resultId = resultId;
        this.memberId = memberId;
    }

    
    public MatchResultDTO(String resultId, String memberId, double totalPoint, boolean result, String matchId) {
        this.resultId = resultId;
        this.memberId = memberId;
        this.totalPoint = totalPoint;
        this.result = result;
        this.matchId = matchId;
    }

    public String getResultId() {
        return resultId;
    }

    public void setResultId(String resultId) {
        this.resultId = resultId;
    }

    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    public double getTotalPoint() {
        return totalPoint;
    }

    public void setTotalPoint(double totalPoint) {
        this.totalPoint = totalPoint;
    }

    public boolean isResult() {
        return result;
    }

    public void setResult(boolean result) {
        this.result = result;
    }

    public String getMatchId() {
        return matchId;
    }

    public void setMatchId(String matchId) {
        this.matchId = matchId;
    }

    
}
