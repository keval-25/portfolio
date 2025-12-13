package com.keval.portfolio.controller;

import com.keval.portfolio.dto.ClientDTO;
import com.keval.portfolio.service.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping(path = "/clients")
public class ClientController {


    @Autowired
    private ClientDTO clientDTO;
    @Autowired
    private ClientService clientService;

    @GetMapping("/all-clients")
    public List<ClientDTO> getAllUsers(){

        List<ClientDTO> clientList = new ArrayList<>();
        try{
            clientList = clientService.getAllClients();
        }
        catch(Exception e){

        }
        return clientList;
    }

    @GetMapping("/{encodedEmn}")
    public ClientDTO getClientByEmn(@PathVariable("encodedEmn") String encodedEmn){

        try{
            clientDTO = clientService.getSingleClient(encodedEmn);
        }
        catch(Exception e){

        }
        return clientDTO;
    }

    @PostMapping(path = "/single-client", consumes = "application/json", produces = "application/json")
    public String saveClientData(@RequestBody ClientDTO clientDTO){

        String response = null;
        try{
            response = clientService.saveSingleClient(clientDTO);
        }
        catch(Exception e){

        }
        return response;
    }

    @PostMapping(path = "/batch-of-client", consumes = "application/json", produces = "application/json")
    public String saveListOfClientData(@RequestBody List<ClientDTO> clientDtoList){

        String response = null;
        try{
            response = clientService.saveBatchOfClients(clientDtoList);
        }
        catch(Exception e){

        }
        return response;
    }
}
