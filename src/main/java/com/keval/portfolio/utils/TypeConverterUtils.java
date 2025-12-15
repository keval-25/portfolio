package com.keval.portfolio.utils;

import com.keval.portfolio.dto.ClientDTO;
import com.keval.portfolio.dto.UserDTO;
import com.keval.portfolio.model.Client;
import com.keval.portfolio.model.User;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
public class TypeConverterUtils {

    //Older approach which has a lot of boiler plate code
    /*
    public User userDtoToModel(UserDTO userDTO){

        User user = new User();
        user.setId(userDTO.getId());
        user.setUserName(userDTO.getUserName());
        user.setEmail(userDTO.getEmail());
        user.setPassword(userDTO.getPassword());
        user.setClientList(clientListDtoToModel(userDTO.getClientList()));
        return user;
    }

    public UserDTO usermodelToDto(User user){

        UserDTO userDTO = new UserDTO();
        userDTO.setId(user.getId());
        userDTO.setUserName(user.getUserName());
        userDTO.setEmail(user.getEmail());
        userDTO.setPassword(user.getPassword());
        userDTO.setClientList(clientListModelToDto(user.getClientList()));
        return userDTO;
    }

    public Client clientDtoToModel(ClientDTO clientDTO){

        Client client = new Client();
        client.setId(clientDTO.getId());
        client.setEmn(clientDTO.getEmn());
        client.setDescription(clientDTO.getDescription());
        client.setUserList(userListDtoToModel(clientDTO.getUserList()));
        return client;
    }

    public ClientDTO clientModelToDto(Client client){

        ClientDTO clientDTO = new ClientDTO();
        clientDTO.setId(client.getId());
        clientDTO.setEmn(client.getEmn());
        clientDTO.setDescription(client.getDescription());
        clientDTO.setUserList(userListModelToDto(client.getUserList()));
        return clientDTO;
    }

    public List<User> userListDtoToModel(List<UserDTO> userDtoList){

        List<User> userList = new ArrayList<>();

        if(userDtoList != null && userDtoList.size() > 0){

            for(UserDTO userDTO : userDtoList){

                User user = new User();
                user.setId(userDTO.getId());
                user.setUserName(userDTO.getUserName());
                user.setEmail(userDTO.getEmail());
                user.setPassword(userDTO.getPassword());
                user.setClientList(null);
            }
        }
        return userList;
    }

    public List<UserDTO> userListModelToDto(List<User> userList){

        List<UserDTO> userDtoList = new ArrayList<>();

        if(userList != null && userList.size() > 0){

            for(User user : userList){

                UserDTO userDTO = new UserDTO();
                userDTO.setId(user.getId());
                userDTO.setUserName(user.getUserName());
                userDTO.setEmail(user.getEmail());
                userDTO.setPassword(user.getPassword());
                userDTO.setClientList(null);
            }
        }
        return userDtoList;
    }

    public List<Client> clientListDtoToModel(List<ClientDTO> clientDtoList){

        List<Client> clientList = new ArrayList<>();

        if(clientDtoList != null && clientDtoList.size() > 0){

            for(ClientDTO clientDTO : clientDtoList){

                Client client = new Client();
                client.setId(clientDTO.getId());
                client.setEmn(clientDTO.getEmn());
                client.setDescription(clientDTO.getDescription());
                client.setUserList(null);
            }
        }
        return clientList;
    }

    public List<ClientDTO> clientListModelToDto(List<Client> clientList){

        List<ClientDTO> clientDtoList = new ArrayList<>();

        if(clientList != null && clientList.size() > 0){

            for(Client client : clientList){

                ClientDTO clientDTO = new ClientDTO();
                clientDTO.setId(client.getId());
                clientDTO.setEmn(client.getEmn());
                clientDTO.setDescription(client.getDescription());
                clientDTO.setUserList(null);
            }
        }
        return clientDtoList;
    }
     */

    //Approach with builder annotations and stream api for more cleaner code
    public User dtoToModel(UserDTO userDTO){

        if(userDTO == null) return null;

        return User.builder()
                .id(userDTO.getId())
                .email(userDTO.getEmail())
                .password(userDTO.getPassword())
                .userName(userDTO.getUserName())
                .clientList(null)
                .build();
    }

    public UserDTO modelToDto(User user){

        if(user == null) return null;

        return UserDTO.builder()
                .id(user.getId())
                .email(user.getEmail())
                .password(user.getPassword())
                .userName(user.getUserName())
                .clientList(
                        Optional.ofNullable(user.getClientList())
                                .filter(list -> !list.isEmpty())
                                .map(this::clientListModelToDto)
                                .orElse(null)
                )
                .build();
    }

    public Client dtoToModel(ClientDTO clientDTO){

        if(clientDTO == null) return null;

        return Client.builder()
                .id(clientDTO.getId())
                .description(clientDTO.getDescription())
                .emn(clientDTO.getEmn())
                .userList(
                        Optional.ofNullable(clientDTO.getUserList())
                                .filter(list -> !list.isEmpty())
                                .map(this::userListDtoToModel)
                                .orElse(null)
                )
                .build();
    }

    public ClientDTO modelToDto(Client client){

        if(client == null) return null;

        return ClientDTO.builder()
                .id(client.getId())
                .description(client.getDescription())
                .emn(client.getEmn())
                .userList(
                        Optional.ofNullable(client.getUserList())
                                .filter(list -> !list.isEmpty())
                                .map(this::userListModelToDto)
                                .orElse(null)
                )
                .build();
    }

    public List<UserDTO> userListModelToDto(List<User> userList){

        return Optional.ofNullable(userList)
                .orElse(List.of())
                .stream()
                .map( user -> UserDTO.builder()
                        .id(user.getId())
                        .userName(user.getUserName())
                        .password(user.getPassword())
                        .email(user.getEmail())
                        .clientList(null)
                        .build())
                .toList();
    }

    public List<User> userListDtoToModel(List<UserDTO> userDtoList){

        return Optional.ofNullable(userDtoList)
                .orElse(List.of())
                .stream()
                .map(
                    userDto -> User.builder()
                            .id(userDto.getId())
                            .userName(userDto.getUserName())
                            .password(userDto.getPassword())
                            .email(userDto.getEmail())
                            .clientList(null)
                            .build()
                )
                .toList();
    }

    public List<Client> clientListDtoToModel(List<ClientDTO> clientDtoList){

        return Optional.ofNullable(clientDtoList)
                .orElse(List.of())
                .stream()
                .map(
                       clientDTO -> Client.builder()
                                .id(clientDTO.getId())
                                .description(clientDTO.getDescription())
                                .emn(clientDTO.getEmn())
                                .userList(null)
                                .build()
                )
                .toList();
    }

    public List<ClientDTO> clientListModelToDto(List<Client> clientList){

        return Optional.ofNullable(clientList)
                .orElse(List.of())
                .stream()
                .map(
                        client -> ClientDTO.builder()
                                .id(client.getId())
                                .description(client.getDescription())
                                .emn(client.getEmn())
                                .userList(null)
                                .build()
                )
                .toList();
    }

}

//Used in real world applications which totally reduces code for mapping data
/*
@Mapper(componentModel = "spring")
interface UserMapper {

    User toEntity(UserDTO dto);

    UserDTO toDto(User entity);

    List<User> toEntityList(List<UserDTO> dtoList);

    List<UserDTO> toDtoList(List<User> entityList);
}
 */
