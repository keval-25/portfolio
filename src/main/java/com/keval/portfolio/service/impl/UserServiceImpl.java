package com.keval.portfolio.service.impl;

import com.keval.portfolio.dto.UserDTO;
import com.keval.portfolio.model.User;
import com.keval.portfolio.repository.UserRepository;
import com.keval.portfolio.service.UserService;
import com.keval.portfolio.utils.BasicUtils;
import com.keval.portfolio.utils.TypeConverterUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    TypeConverterUtils typeConverterUtils;
    @Autowired
    UserRepository userRepository;
    @Autowired
    BasicUtils basicUtils;

    @Override
    public List<UserDTO> getAllUsers() {

        List<UserDTO> userDtoList = typeConverterUtils.userListModelToDto(userRepository.getAllUsers());
        return userDtoList;
    }

    @Override
    public UserDTO getSingleUser(String encodedEmail) {

        String decodedEmail = basicUtils.decodeEmail(encodedEmail);
        UserDTO userDTO = typeConverterUtils.modelToDto(userRepository.getUserByEmail(decodedEmail).orElse(null));
        return userDTO;
    }

    @Override
    public String saveSingleUser(UserDTO userDTO) {

        String response = "";
        try{
            userRepository.save(typeConverterUtils.dtoToModel(userDTO));
            response = "User Saved Successfully!!!!!";
        }
        catch(Exception e){
            response = "Error while saving the user : "+e.getLocalizedMessage();
        }
        return response;
    }

    @Override
    public String saveBatchOfUsers(List<UserDTO> userDtoList) {

        String response = "";
        try{
            userRepository.saveAll(typeConverterUtils.userListDtoToModel(userDtoList));
            response = "Full Batch of Users is Saved Successfully!!!!!";
        }
        catch(Exception e){
            response = "Error while saving the user batch :"+e.getLocalizedMessage();
        }

        return response;
    }
}
