package com.Hypeday.user.repository;

import com.Hypeday.user.entity.User;
import com.Hypeday.user.entity.UserContact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;   // ✅ Spring Data'simport org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface UserContactRepository extends JpaRepository<UserContact, Long> {

    @Modifying
    @Query("DELETE FROM UserContact c WHERE c.owner.id = :ownerId")
    void deleteAllByOwnerId(@Param("ownerId") Long ownerId);

    // mutual match: users I saved AND who saved me
    @Query("""
        SELECT u FROM User u
        WHERE u.phone IN (SELECT c.phone FROM UserContact c WHERE c.owner.id = :me)
          AND EXISTS (SELECT 1 FROM UserContact c2
                      WHERE c2.owner.id = u.id AND c2.phone = :myPhone)
        """)
    List<User> findMutualFriends(@Param("me") Long me, @Param("myPhone") String myPhone);


    @Query("""
    SELECT COUNT(u) FROM User u
    WHERE u.phone IN (SELECT c.phone FROM UserContact c WHERE c.owner.id = :me)
      AND EXISTS (SELECT 1 FROM UserContact c2
                  WHERE c2.owner.id = u.id AND c2.phone = :myPhone)
    """)
    long countMutualFriends(@Param("me") Long me, @Param("myPhone") String myPhone);
}