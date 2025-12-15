package com.keval.portfolio.repository;

import com.keval.portfolio.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    @Query(value="SELECT * FROM T_USR_MASTER", nativeQuery=true)
    public List<User> getAllUsers();

    @Query("SELECT u FROM User u LEFT JOIN FETCH u.clientList where u.email = :email")
    public Optional<User> getUserByEmail(@Param("email") String email);
}
