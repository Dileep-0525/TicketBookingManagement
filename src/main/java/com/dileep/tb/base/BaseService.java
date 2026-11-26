package com.dileep.tb.base;

import java.util.List;

public interface BaseService<E, D, ID> {

	D save(D dto);

	D update(ID id, D dto);

	void delete(ID id);

	D findById(ID id);

	List<D> findAll();

}
