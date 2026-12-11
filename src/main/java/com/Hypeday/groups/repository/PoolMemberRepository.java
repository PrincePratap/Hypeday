package com.Hypeday.groups.repository;

import com.Hypeday.groups.PoolMember;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface PoolMemberRepository extends JpaRepository<PoolMember, Long> {

    List<PoolMember> findByPoolId(Long poolId);

    Optional<PoolMember> findByPoolIdAndUserId(Long poolId, Long userId);

    boolean existsByPoolIdAndUserId(Long poolId, Long userId);

    long countByPoolId(Long poolId);
}

