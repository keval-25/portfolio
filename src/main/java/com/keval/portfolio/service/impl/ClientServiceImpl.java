package com.keval.portfolio.service.impl;

import com.keval.portfolio.dto.ClientDTO;
import com.keval.portfolio.model.Client;
import com.keval.portfolio.repository.ClientRepository;
import com.keval.portfolio.service.ClientService;
import com.keval.portfolio.utils.BasicUtils;
import com.keval.portfolio.utils.TypeConverterUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ClientServiceImpl implements ClientService {

    @Autowired
    TypeConverterUtils typeConverterUtils;
    @Autowired
    ClientRepository clientRepository;
    @Autowired
    BasicUtils basicUtils;

    @Override
    public List<ClientDTO> getAllClients() {

        List<Client> clientList = clientRepository.getAllClients();
        List<ClientDTO> clientDtoList = typeConverterUtils.clientListModelToDto(clientList);
        return clientDtoList;
    }

    @Override
    public ClientDTO getSingleClient(String encodedEmn) {

        String decodedEmn = basicUtils.decodeEmn(encodedEmn);
        ClientDTO clientDTO = typeConverterUtils.modelToDto(clientRepository.getClientByEmn(decodedEmn).orElse(null));
        return clientDTO;
    }

    @Override
    public String saveSingleClient(ClientDTO clientDTO) {

        String response = "";
        try{
            clientRepository.save(typeConverterUtils.dtoToModel(clientDTO));
            response = "Client Saved Successfully!!!!!";
        }
        catch(Exception e){
            response = "Error Saving Client : "+e.getLocalizedMessage();
        }
        return response;
    }

    @Override
    public String saveBatchOfClients(List<ClientDTO> clientDtoList) {

        String response = "";

        try{
            List<Client> listOfClient = new ArrayList<>();
            for(ClientDTO clientDTO : clientDtoList){
                listOfClient.add(typeConverterUtils.dtoToModel(clientDTO));
            }
            clientRepository.saveAll(listOfClient);
            response = "Client Batch Saved Successfully!!!!!";
        }
        catch(Exception e){
            response = "Error Saving Client Batch : "+e.getLocalizedMessage();
        }
        return response;
    }
}
