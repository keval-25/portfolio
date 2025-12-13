package com.keval.portfolio.controller;

import com.keval.portfolio.dto.UserDTO;
import com.keval.portfolio.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping(path = "/users")
public class UserController {


    @Autowired
    private UserDTO userDTO;
    @Autowired
    private UserService userService;

    @GetMapping("/all-users")
    public List<UserDTO> getAllUsers(){

        List<UserDTO> userList = new ArrayList<>();
        try{
            userList = userService.getAllUsers();
        }
        catch(Exception e){

        }
        return userList;
    }

    @GetMapping("/{encodedEmail}")
    public UserDTO getUserByEmail(@PathVariable("encodedEmail") String encodedEmail){

        try{
            userDTO = userService.getSingleUser(encodedEmail);
        }
        catch(Exception e){

        }
        return userDTO;
    }

    @PostMapping(path = "/single-user", consumes = "application/json", produces = "application/json")
    public String saveUserData(@RequestBody UserDTO userDTO){

        String response = null;
        try{
            response = userService.saveSingleUser(userDTO);
        }
        catch(Exception e){

        }
        return response;
    }

    @PostMapping(path = "/batch-of-user", consumes = "application/json", produces = "application/json")
    public String saveListOfUserData(@RequestBody List<UserDTO> userDtoList){

        String response = null;
        try{
            response = userService.saveBatchOfUsers(userDtoList);
        }
        catch(Exception e){

        }
        return response;
    }
}
