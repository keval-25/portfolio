package com.keval.portfolio.model;

import jakarta.persistence.*;
import lombok.Builder;

import java.util.List;

@Table(name="T_CLI_MASTER")
@Entity
@Builder
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="client_id")
    private Long id;

    @Column(name="decsription")
    private String description;

    @Column(name="emn")
    private String emn;

    @ManyToMany(cascade = CascadeType.PERSIST)
    @JoinTable(
            name="T_CLI_USR_CHILD",
            joinColumns = @JoinColumn(name="clientId"),
            inverseJoinColumns = @JoinColumn(name="userId")
    )
    private List<User> userList;

    public Client(){

        this.id = 0L;
        this.description = null;
        this.emn = null;
        this.userList = null;
    }
    public Client(Long id, String description, String emn, List<User> userList){

        this.id = id;
        this.description = description;
        this.emn = emn;
        this.userList = userList;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public String getEmn() {
        return emn;
    }
    public void setEmn(String emn) {
        this.emn = emn;
    }
    public List<User> getUserList() {
        return userList;
    }
    public void setUserList(List<User> userList) {
        this.userList = userList;
    }
}
