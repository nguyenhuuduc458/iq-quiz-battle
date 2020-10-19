package utils.DTO;

import java.util.Date;

public class MemberDTO {

    private String id;
    private String username;
    private String firstname;
    private String lastname;
    private String sex; 
    private String birthday;
    private String password;
    private int idRole = 2; // 1 là admin 2 là thành viên
    private int IQpoint = 0;
    private int accumulatePoint = 0;
    private boolean isActive = true;

    public MemberDTO() {
    }

    public MemberDTO(String id, String username, String firstname, String lastname, String sex, String birthday, String password) {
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

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getBirthday() {
        return birthday;
    }

    public void setBirthday(String birthday) {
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

    public String getFullName() {
        return this.firstname + " " + this.lastname;
    }
    @Override
    public String toString() {
        return "MemberDTO{"
                + "id='" + id + '\''
                + ", username='" + username + '\''
                + ", firstname='" + firstname + '\''
                + ", lastname='" + lastname + '\''
                + ", sex=" + sex
                + ", birthday=" + birthday
                + ", password='" + password + '\''
                + ", idRole=" + idRole
                + ", IQpoint=" + IQpoint
                + ", accumulatePoint=" + accumulatePoint
                + ", isActive=" + isActive
                + '}';
    }
}
