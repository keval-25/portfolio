package com.keval.portfolio.service;

import com.keval.portfolio.dto.ClientDTO;

import java.util.List;

public interface ClientService {

    public List<ClientDTO> getAllClients();
    public ClientDTO getSingleClient(String encodedEmn);
    public String saveSingleClient(ClientDTO clientDTO);
    public String saveBatchOfClients(List<ClientDTO> clientDtoList);
}
