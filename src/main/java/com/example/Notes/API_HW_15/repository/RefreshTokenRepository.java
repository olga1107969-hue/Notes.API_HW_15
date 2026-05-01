package com.example.Notes.API_HW_15.repository;

import com.example.Notes.API_HW_15.entity.RefreshToken;
import com.example.Notes.API_HW_15.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {
    Optional<RefreshToken> findByToken(String token);
    void deleteByUser(User user);
}
