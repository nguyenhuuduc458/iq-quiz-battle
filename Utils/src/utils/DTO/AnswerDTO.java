package utils.DTO;

public class AnswerDTO {
    private String id;
    private String content;
    private boolean isTrue;
    private String questionId;

    public AnswerDTO() {
    }

    public AnswerDTO(String id, String content, boolean isTrue, String questionId) {
        this.id = id;
        this.content = content;
        this.isTrue = isTrue;
        this.questionId = questionId;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public boolean isIsTrue() {
        return isTrue;
    }

    public void setIsTrue(boolean isTrue) {
        this.isTrue = isTrue;
    }

    public String getQuestionId() {
        return questionId;
    }

    public void setQuestionId(String questionId) {
        this.questionId = questionId;
    }
    
    
}
