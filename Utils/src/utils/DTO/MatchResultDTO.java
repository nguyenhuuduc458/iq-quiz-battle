package utils.DTO;

public class MatchResultDTO {
    private String resultId;
    private String memberId;
    private double totalPoint;
    private boolean result;
    private String matchId;

    @Override
    public String toString() {
        return "MatchResultDTO{" +
                "resultId=" + resultId +
                ", memberId=" + memberId +
                ", totalPoint=" + totalPoint +
                ", result=" + result +
                ", matchId=" + matchId +
                '}';
    }

}
