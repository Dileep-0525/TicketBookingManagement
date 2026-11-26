package com.dileep.tb.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dileep.tb.base.BaseController;
import com.dileep.tb.base.BaseService;
import com.dileep.tb.entity.UserEntity;
import com.dileep.tb.record.UserRecord;
@RequestMapping("/users")
@RestController
public class UserController extends BaseController<UserEntity, UserRecord, Long>{

	protected UserController(BaseService<UserEntity, UserRecord, Long> baseService) {
		super(baseService);
	}

}
