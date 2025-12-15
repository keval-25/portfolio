package com.keval.portfolio.repository;

import com.keval.portfolio.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {

    @Query(value="SELECT * FROM T_CLI_MASTER", nativeQuery=true)
    public List<Client> getAllClients();

    @Query("SELECT c FROM Client c LEFT JOIN FETCH c.userList where c.emn = :emn")
    public Optional<Client> getClientByEmn(@Param("emn") String emn);
}
