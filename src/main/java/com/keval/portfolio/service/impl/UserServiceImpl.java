package com.keval.portfolio.service.impl;

import com.keval.portfolio.dto.ClientDTO;
import com.keval.portfolio.dto.UserDTO;
import com.keval.portfolio.model.Client;
import com.keval.portfolio.model.User;
import com.keval.portfolio.repository.ClientRepository;
import com.keval.portfolio.repository.UserRepository;
import com.keval.portfolio.service.UserService;
import com.keval.portfolio.utils.BasicUtils;
import com.keval.portfolio.utils.TypeConverterUtils;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    TypeConverterUtils typeConverterUtils;
    @Autowired
    UserRepository userRepository;
    @Autowired
    BasicUtils basicUtils;
    @Autowired
    ClientRepository clientRepository;

    @Override
    public List<UserDTO> getAllUsers() {

        List<UserDTO> userDtoList = typeConverterUtils.userListModelToDto(userRepository.getAllUsers());
        return userDtoList;
    }

    @Override
    public UserDTO getSingleUser(String encodedEmail) {

        String decodedEmail = basicUtils.decodeEmail(encodedEmail);
        Optional<User> user = userRepository.getUserByEmail(decodedEmail);
        UserDTO userDTO = typeConverterUtils.modelToDto(user.orElse(null));
        return userDTO;
    }

    @Override
    @Transactional
    public String saveSingleUser(UserDTO userDTO) {

        String response = "";
        try{
            userDTO.setId(null);
            User user = userRepository.save(typeConverterUtils.dtoToModel(userDTO));

            for(ClientDTO clientDTO : userDTO.getClientList()){
                Client client = clientRepository.findById(clientDTO.getId()).orElseThrow(()->new RuntimeException("Error Fetching Client"));
                client.getUserList().add(user);
            }
            response = "User Saved Successfully!!!!!";
        }
        catch(Exception e){
            response = "Error while saving the user : "+e.getLocalizedMessage();
        }
        return response;
    }

    @Override
    @Transactional
    public String saveBatchOfUsers(List<UserDTO> userDtoList) {

        String response = "";
        try{

            List<User> userList =  userRepository.saveAll(typeConverterUtils.userListDtoToModel(userDtoList));

            Map<String,User> mapUserWithEmail = userList.stream().collect(Collectors.toMap(User :: getEmail, user -> user));
            for(UserDTO userDTO : userDtoList){

                for(ClientDTO clientDTO : userDTO.getClientList()){

                    Client client = clientRepository.findById(clientDTO.getId()).orElseThrow(()-> new RuntimeException("Error Fetching client for saving batch of users"));
                    client.getUserList().add(mapUserWithEmail.get(userDTO.getEmail()));
                }
            }
            response = "Full Batch of Users is Saved Successfully!!!!!";
        }
        catch(Exception e){
            response = "Error while saving the user batch :"+e.getLocalizedMessage();
        }

        return response;
    }
}
