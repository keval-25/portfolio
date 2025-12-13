package com.keval.portfolio.model;

import jakarta.persistence.*;
import lombok.Builder;

import java.util.List;

@Table(name= "T_USR_MASTER")
@Entity
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="user_id")
    private Long id;

    @Column(name="user_name")
    private String userName;

    @Column(name="email")
    private String email;

    @Column(name="password")
    private String password;

    @ManyToMany(mappedBy="userList")
    private List<Client> clientList;

    public User(){
        this.id = 0L;
        this.userName = null;
        this.email = null;
        this.password = null;
        this.clientList = null;
    }

    public User(Long id, String userName, String email, String password, List<Client> clientList){

        this.id = id;
        this.userName = userName;
        this.email = email;
        this.password = password;
        this.clientList = clientList;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getUserName() {
        return userName;
    }
    public void setUserName(String userName) {
        this.userName = userName;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public List<Client> getClientList() {
        return clientList;
    }
    public void setClientList(List<Client> clientList) {
        this.clientList = clientList;
    }
}
