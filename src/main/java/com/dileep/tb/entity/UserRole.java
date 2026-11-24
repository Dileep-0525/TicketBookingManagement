package com.ticketbooking.entity;
import jakarta.persistence.*;
import lombok.Getter; import lombok.Setter; import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.time.LocalDateTime;

@Getter @Setter @NoArgsConstructor
@Entity @Table(name="user_roles")
public class UserRole {
    @EmbeddedId private UserRoleId id;

    @MapsId("userId")
    @ManyToOne(fetch=FetchType.LAZY, optional=false)
    @JoinColumn(name="user_id", nullable=false)
    private User user;

    @MapsId("roleId")
    @ManyToOne(fetch=FetchType.LAZY, optional=false)
    @JoinColumn(name="role_id", nullable=false)
    private Role role;

    @Column(name="created_at") private LocalDateTime createdAt;
}
