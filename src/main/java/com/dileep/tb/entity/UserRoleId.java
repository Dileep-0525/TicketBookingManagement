//package com.ticketbooking.entity;
//import jakarta.persistence.*;
//import lombok.Getter; import lombok.Setter; import lombok.NoArgsConstructor;
//import java.io.Serializable;
//import java.util.Objects;
//
//@Getter @Setter @NoArgsConstructor
//@Embeddable
//public class UserRoleId implements Serializable {
//    @Column(name="user_id") private Long userId;
//    @Column(name="role_id") private Long roleId;
//
//    public UserRoleId(Long userId, Long roleId) { this.userId=userId; this.roleId=roleId; }
//
//    @Override public boolean equals(Object o) {
//        if (this == o) return true;
//        if (!(o instanceof UserRoleId that)) return false;
//        return Objects.equals(userId, that.userId) && Objects.equals(roleId, that.roleId);
//    }
//    @Override public int hashCode() { return Objects.hash(userId, roleId); }
//}
