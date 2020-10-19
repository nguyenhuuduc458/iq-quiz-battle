package utils.DTO;

public class QuestionDTO {
    private String id;
    private String questionTypeId;
    private String content;

    public QuestionDTO() {
    }

    public QuestionDTO(String id, String questionTypeId, String content) {
        this.id = id;
        this.questionTypeId = questionTypeId;
        this.content = content;
    }

    
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getQuestionTypeId() {
        return questionTypeId;
    }

    public void setQuestionTypeId(String questionTypeId) {
        this.questionTypeId = questionTypeId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

}
