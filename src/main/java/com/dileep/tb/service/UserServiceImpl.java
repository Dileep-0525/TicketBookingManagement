package com.dileep.tb.service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import com.dileep.tb.base.BaseMapper;
import com.dileep.tb.base.BaseServiceImpl;
import com.dileep.tb.entity.UserEntity;
import com.dileep.tb.record.UserRecord;

@Service
public class UserServiceImpl  extends BaseServiceImpl<UserEntity, UserRecord, Long>  {

	protected UserServiceImpl(JpaRepository<UserEntity, Long> repository, Class<UserEntity> entityClass,
			Class<UserRecord> dtoClass, BaseMapper<UserEntity, UserRecord> mapper) {
		super(repository, entityClass, dtoClass, mapper);
		// TODO Auto-generated constructor stub
	}

}
