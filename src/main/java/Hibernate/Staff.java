package Hibernate;

import jakarta.persistence.*;

@Entity
@Table(name = "staff")
public class Staff {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_STAFF")
    private int id_staff;

    @Column(name = "NAME")
    private String name;

    @Column(name = "PHONE")
    private String phone;

    @Column(name = "SEX")
    private String sex;

    @Column(name = "POSITION")
    private String position;

    @Column(name = "NAME_LOGIN")
    private String name_login;

    @Column(name = "PASS")
    private String pass;

    @Column(name = "STATUSLOGIN")
    private int status_login;

    public Staff() {
    }

    public int getId_staff() {
        return id_staff;
    }

    public void setId_staff(int id_staff) {
        this.id_staff = id_staff;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getName_login() {
        return name_login;
    }

    public void setName_login(String name_login) {
        this.name_login = name_login;
    }

    public String getPass() {
        return pass;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }

    public int getStatus_login() {
        return status_login;
    }

    public void setStatus_login(int status_login) {
        this.status_login = status_login;
    }

    public Staff(int id_staff, String name, String phone, String sex, String position, String name_login, String pass) {
        this.id_staff = id_staff;
        this.name = name;
        this.phone = phone;
        this.sex = sex;
        this.position = position;
        this.name_login = name_login;
        this.pass = pass;
    }
}
