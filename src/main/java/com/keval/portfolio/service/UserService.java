package com.keval.portfolio.service;

import com.keval.portfolio.dto.UserDTO;

import java.util.List;

public interface UserService {

    public List<UserDTO> getAllUsers();
    public UserDTO getSingleUser(String encodedEmail);
    public String saveSingleUser(UserDTO userDTO);
    public String saveBatchOfUsers(List<UserDTO> userDtoList);
}
