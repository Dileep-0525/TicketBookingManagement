package com.dileep.tb.base;

import jakarta.persistence.MappedSuperclass;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@MappedSuperclass
public abstract class NameBaseEntity extends BaseEntity{

	@NotNull(message = "Name is required")
	private String name;
	
}
