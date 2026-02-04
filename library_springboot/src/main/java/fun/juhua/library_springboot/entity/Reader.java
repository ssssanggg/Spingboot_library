package fun.juhua.library_springboot.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;


public class Reader {
    //id
    @TableId(type = IdType.INPUT)
    private String id;
    //名
    private String name;
    //密
    private String password;
    //性
    private String gender;
    //电
    private String telephone;
    //邮
    private String grade;

    private String bstate;

    private String cardID;

    private String email;

    private String studyID;


    public Reader(String id, String name, String password, String gender, String telephone, String grade,String bstate,String cardID,String email,String studyID) {

        this.id = id;
        this.name = name;
        this.password = password;
        this.gender = gender;
        this.telephone = telephone;
        this.grade = grade;
        this.bstate=bstate;
        this.cardID=cardID;
        this.email=email;
        this.studyID=studyID;
    }

    public Reader() {
    }


    public String getId() {
        return id;
    }


    public void setId(String id) {
        this.id = id;
    }


    public String getName() {
        return name;
    }


    public void setName(String name) {
        this.name = name;
    }


    public String getPassword() {
        return password;
    }


    public void setPassword(String password) {
        this.password = password;
    }


    public String getGender() {
        return gender;
    }


    public void setGender(String gender) {
        this.gender = gender;
    }


    public String getTelephone() {
        return telephone;
    }


    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String email) {
        this.grade = grade;
    }

    public String getBstate() { return  bstate; }

    public void setBstate(String bstate) { this.bstate = bstate; }


    public String getCardID() {
        return  cardID;
    }

    public void setCardID(String cardID) { this.cardID = cardID; }

    public String getEmail() {
        return  email;
    }

    public void setEmail(String email) { this.email = email; }

    public String getStudyID() {
        return  studyID;
    }

    public void setStudyID(String studyID) { this.studyID = studyID; }



    @Override
    public String toString() {
        return "Reader{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", password='" + password + '\'' +
                ", gender='" + gender + '\'' +
                ", telephone='" + telephone + '\'' +
                ", grade='" + grade + '\'' +
                ", bstate='"+bstate+'\'' +
                ", cardID='"+cardID+'\''+
                ", email=' "+email+'\''+
                ", studyID=' "+studyID+'\''+
                '}';
    }
}
