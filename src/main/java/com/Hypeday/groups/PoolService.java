package com.Hypeday.groups;

import com.Hypeday.common.ApiException;
import com.Hypeday.groups.enums.PoolStatus;
import com.Hypeday.groups.enums.PoolType;
import com.Hypeday.groups.repository.PoolMemberRepository;
import com.Hypeday.groups.repository.PoolRepository;
import com.Hypeday.user.repository.UserRepository;
import com.Hypeday.wishlist.WishlistItemRepository;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.RequiredArgsConstructor;
import lombok.val;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PoolService {

    private final PoolRepository poolRepository;
    private final PoolMemberRepository poolMemberRepository;
    private final UserRepository userRepository;
    private final WishlistItemRepository wishlistItemRepository;

    @Transactional
    public PoolDTO.PoolResponse createPool(Long me, PoolDTO.CreatePoolRequest req) {
        if (req.type() == PoolType.GIFT && req.itemId() == null) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Gift pool needs an item");
        }

        Pool pool = new Pool();
        pool.setTitle(req.title());
        pool.setDescription(req.description());
        pool.setType(req.type());
        pool.setTargetInPaise(req.targetInPaise());
        pool.setDeadline(req.deadline());
        pool.setOrganizer(userRepository.getReferenceById(me));
        if (req.itemId() != null) {
            pool.setItem(wishlistItemRepository.getReferenceById(req.itemId()));
        }

        pool.addMember(newMember(me));                       // organizer joins first
        if (req.memberIds() != null) {
            new HashSet<>(req.memberIds()).stream()          // remove duplicates
                    .filter(id -> !id.equals(me))
                    .forEach(id -> pool.addMember(newMember(id)));
        }

        return toResponse(poolRepository.save(pool));        // cascade saves members too
    }

    @Transactional(readOnly = true)
    public List<PoolDTO.PoolResponse> myPools(Long me) {
        return poolRepository.findPoolsOfUser(me).stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public PoolDTO.PoolResponse getPool(Long me, Long poolId) {
        Pool pool = findPool(poolId);
        if (!poolMemberRepository.existsByPoolIdAndUserId(poolId, me)) {
            throw new ApiException(HttpStatus.FORBIDDEN, "You're not in this pool");
        }
        return toResponse(pool);
    }

    @Transactional
    public PoolDTO.PoolResponse addMembers(Long me, Long poolId, List<Long> userIds) {
        Pool pool = findPool(poolId);
        if (!pool.getOrganizer().getId().equals(me)) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Only the organizer can add members");
        }
        if (pool.getStatus() != PoolStatus.OPEN) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Pool is closed");
        }
        for (Long id : new HashSet<>(userIds)) {
            if (!poolMemberRepository.existsByPoolIdAndUserId(poolId, id)) {
                pool.addMember(newMember(id));
            }
        }
        return toResponse(pool);
    }

    // ---------- helpers ----------

    private Pool findPool(Long poolId) {
        return poolRepository.findById(poolId)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Pool not found"));
    }

    private PoolMember newMember(Long userId) {
        PoolMember m = new PoolMember();
        m.setUser(userRepository.getReferenceById(userId));
        return m;
    }

    private PoolDTO.PoolResponse toResponse(Pool p) {
        List<PoolDTO.MemberResponse> members = p.getMembers().stream()
                .map(m -> new PoolDTO.MemberResponse(m.getUser().getId(), m.getUser().getName(),
                        m.getPledgedInPaise(), m.getPaidInPaise()))
                .toList();
        return new PoolDTO.PoolResponse(p.getId(), p.getTitle(), p.getDescription(),
                p.getType(), p.getStatus(), p.getTargetInPaise(), p.getCollectedInPaise(),
                p.getDeadline(), p.getOrganizer().getId(), members);
    }

    @Transactional
    public PoolDTO.PoolResponse join(Long me, Long poolId, long pledgedInPaise) {
        Pool pool = findPool(poolId);                       // 404 if missing

        if (pool.getStatus() != PoolStatus.OPEN) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Pool is closed");
        }

        Optional<PoolMember> existing = poolMemberRepository.findByPoolIdAndUserId(poolId, me);
        if (existing.isPresent()) {
            existing.get().setPledgedInPaise(pledgedInPaise);   // already in: update pledge
        } else {
            PoolMember member = newMember(me);
            member.setPledgedInPaise(pledgedInPaise);
            pool.addMember(member);                             // new: join
        }

        return toResponse(pool);    // no save(): @Transactional saves changes
    }
}