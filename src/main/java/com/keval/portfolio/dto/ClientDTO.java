package com.keval.portfolio.dto;

import lombok.Builder;
import org.springframework.stereotype.Component;

import java.util.List;

@Builder
@Component
public class ClientDTO {

    private Long id;

    private String description;

    private String emn;

    private List<UserDTO> userList;

    public ClientDTO(){

        this.id = 0L;
        this.description = null;
        this.emn = null;
        this.userList = null;
    }
    public ClientDTO(Long id, String description, String emn, List<UserDTO> userList){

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
    public List<UserDTO> getUserList() {
        return userList;
    }
    public void setUserList(List<UserDTO> userList) {
        this.userList = userList;
    }
}
