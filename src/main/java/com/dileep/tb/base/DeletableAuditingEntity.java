package com.dileep.tb.base;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@MappedSuperclass
public abstract class DeletableAuditingEntity extends AudingNameBaseEntity{

	@Column(name="is_active")
	private boolean active =true;
	
}
