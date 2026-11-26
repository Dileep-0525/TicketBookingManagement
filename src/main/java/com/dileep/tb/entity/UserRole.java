//package com.dileep.tb.entity;
//
//import java.time.LocalDateTime;
//
//import com.dileep.tb.base.AudingNameBaseEntity;
//
//import jakarta.persistence.Column;
//import jakarta.persistence.Entity;
//import jakarta.persistence.FetchType;
//import jakarta.persistence.JoinColumn;
//import jakarta.persistence.ManyToOne;
//import jakarta.persistence.MapsId;
//import jakarta.persistence.Table;
//import lombok.Getter;
//import lombok.NoArgsConstructor;
//import lombok.Setter;
//
//@Getter
//@Setter
//@NoArgsConstructor
//@Entity
//@Table(name = "user_roles")
//public class UserRole extends AudingNameBaseEntity{
////	@EmbeddedId
////	private UserRoleId id;
//
//	@MapsId("userId")
//	@ManyToOne(fetch = FetchType.LAZY, optional = false)
//	@JoinColumn(name = "user_id", nullable = false)
//	private UserEntity user;
//
//	@MapsId("roleId")
//	@ManyToOne(fetch = FetchType.LAZY, optional = false)
//	@JoinColumn(name = "role_id", nullable = false)
//	private RoleEntity role;
//
//	@Column(name = "created_at")
//	private LocalDateTime createdAt;
//}
