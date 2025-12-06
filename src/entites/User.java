package entites;

import com.sun.media.sound.SoftMainMixer;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class User {
    private String id;
    private String name;
    private String email;
    private String password;
    private String  phoneNumber;
    private BigDecimal balance;



    public User(String id, String name, String email, String password, String phone, BigDecimal balance) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.phoneNumber = phone;
        this.balance = balance;
    }


    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setPhoneNumber(String phone) {
        this.phoneNumber = phone;
    }
    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }


    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
    public BigDecimal getBalance() {
        return balance;
    }


    @Override
    public String toString() {
        return "User{" +
                "id =" + id + '\'' +
                ", name =" + name + '\'' +
                ",email =" + email + '\'' +
                ",password =" + password + '\'' +
                ",phoneNumber =" + phoneNumber + '\'' +
                ",balance =" + balance + '\'' +"}";
    }


}



