package utils.DTO;

import java.util.Date;

public class MemberDTO {
    private String id;
    private String username;
    private String firstname;
    private String lastname;
    private boolean sex; // false nữ , true nam
    private Date birthday;
    private String password;
    private int idRole = 2; // 1 là admin 2 là thành viên
    private int IQpoint = 0;
    private int accumulatePoint = 0;
    private boolean isActive = true;

    public MemberDTO() {
        new MemberDTO("3298d825-f99c-44fc-860a-f58d8a7ff841",
                "nguyenhuuduc458@gmail.com",
                "Nguyễn",
                "Hữu Đức",
                true,
                new Date(),
                "202CB962AC59075B964B07152D234B70");
    }

    public MemberDTO(String id, String username, String firstname, String lastname, boolean sex, Date birthday, String password) {
        this.id = id;
        this.username = username;
        this.firstname = firstname;
        this.lastname = lastname;
        this.sex = sex;
        this.birthday = birthday;
        this.password = password;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public boolean isSex() {
        return sex;
    }

    public void setSex(boolean sex) {
        this.sex = sex;
    }

    public Date getBirthday() {
        return birthday;
    }

    public void setBirthday(Date birthday) {
        this.birthday = birthday;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getIdRole() {
        return idRole;
    }

    public void setIdRole(int idRole) {
        this.idRole = idRole;
    }

    public int getIQpoint() {
        return IQpoint;
    }

    public void setIQpoint(int IQpoint) {
        this.IQpoint = IQpoint;
    }

    public int getAccumulatePoint() {
        return accumulatePoint;
    }

    public void setAccumulatePoint(int accumulatePoint) {
        this.accumulatePoint = accumulatePoint;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    @Override
    public String toString() {
        return "MemberDTO{" +
                "id='" + id + '\'' +
                ", username='" + username + '\'' +
                ", firstname='" + firstname + '\'' +
                ", lastname='" + lastname + '\'' +
                ", sex=" + sex +
                ", birthday=" + birthday +
                ", password='" + password + '\'' +
                ", idRole=" + idRole +
                ", IQpoint=" + IQpoint +
                ", accumulatePoint=" + accumulatePoint +
                ", isActive=" + isActive +
                '}';
    }
}
