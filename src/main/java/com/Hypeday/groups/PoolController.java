package com.Hypeday.groups;

import com.Hypeday.common.ApiException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/pools")
@RequiredArgsConstructor
public class PoolController {

    private final PoolService poolService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PoolDTO.PoolResponse create(@AuthenticationPrincipal Jwt jwt,
                                       @Valid @RequestBody PoolDTO.CreatePoolRequest req) {
        return poolService.createPool(userId(jwt), req);
    }

    @GetMapping
    public List<PoolDTO.PoolResponse> myPools(@AuthenticationPrincipal Jwt jwt) {
        return poolService.myPools(userId(jwt));
    }

    @GetMapping("/{poolId}")
    public PoolDTO.PoolResponse get(@AuthenticationPrincipal Jwt jwt, @PathVariable Long poolId) {
        return poolService.getPool(userId(jwt), poolId);
    }

    @PostMapping("/{poolId}/members")
    public PoolDTO.PoolResponse addMembers(@AuthenticationPrincipal Jwt jwt, @PathVariable Long poolId,
                                           @Valid @RequestBody PoolDTO.AddMembersRequest req) {
        return poolService.addMembers(userId(jwt), poolId, req.userIds());
    }

    @PostMapping("/{poolId}/join")
    public PoolDTO.PoolResponse join(@AuthenticationPrincipal Jwt jwt, @PathVariable Long poolId,
                                     @Valid @RequestBody PoolDTO.JoinRequest req) {
        return poolService.join(userId(jwt), poolId, req.pledgedInPaise());
    }

    private Long userId(Jwt jwt) {
        String sub = jwt.getSubject();
        if (sub == null) throw new ApiException(HttpStatus.UNAUTHORIZED, "Invalid token");
        return Long.valueOf(sub);
    }
}
