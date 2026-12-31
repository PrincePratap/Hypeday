package com.Hypeday.user.repository;

import com.Hypeday.user.entity.User;
import com.Hypeday.user.enums.UserStatus;
import io.lettuce.core.dynamic.annotation.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // Login and profile
    Optional<User> findByPhone(String phone);
    Optional<User> findByEmail(String email);
    Optional<User> findByUsername(String username);
    @Query("""
    SELECT u FROM User u
    WHERE LOWER(u.name) LIKE LOWER(CONCAT('%', :search, '%'))
       OR LOWER(u.username) LIKE LOWER(CONCAT('%', :search, '%'))
""")
    List<User> findByNameOrUsername(@Param("search") String search);
    boolean existsByPhone(String phone);
    boolean existsByUsername(String username);

    // Search friends (like a search bar)
    List<User> findByUsernameContainingIgnoreCase(String text);
    List<User> findByNameContainingIgnoreCase(String text);

    // Find classmates
    List<User> findByCollege(String college);
    List<User> findByCollegeAndCity(String college, String city);

    // Admin panel
    List<User> findByStatus(UserStatus status);
    long countByStatus(UserStatus status);
    List<User> findByCreatedAtAfter(Instant date);       // new signups
    List<User> findByLastLoginAtBefore(Instant date);    // inactive users

    // Push notifications
    List<User> findByFcmTokenIsNotNull();

}