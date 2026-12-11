package com.Hypeday.groups;

import com.Hypeday.groups.enums.PoolStatus;
import com.Hypeday.groups.enums.PoolType;
import jakarta.validation.constraints.*;

import java.time.LocalDate;
import java.util.List;

public class PoolDTO {

    public record CreatePoolRequest(
            @NotBlank @Size(max = 100) String title,
            @Size(max = 500) String description,
            @NotNull PoolType type,
            @NotNull @Positive Long targetInPaise,
            @FutureOrPresent LocalDate deadline,
            Long itemId,                 // only for GIFT
            List<Long> memberIds         // friends to add, optional
    ) {}

    public record AddMembersRequest(@NotEmpty List<Long> userIds) {}

    public record JoinRequest(@NotNull @PositiveOrZero Long pledgedInPaise) {}

    public record MemberResponse(Long userId, String name,
                                 long pledgedInPaise, long paidInPaise) {}

    public record PoolResponse(Long id, String title, String description,
                               PoolType type, PoolStatus status,
                               long targetInPaise, long collectedInPaise,
                               LocalDate deadline, Long organizerId,
                               List<MemberResponse> members) {}
}