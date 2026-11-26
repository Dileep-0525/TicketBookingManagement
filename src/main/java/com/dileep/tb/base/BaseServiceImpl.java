package com.dileep.tb.base;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public abstract class BaseServiceImpl <E, D, ID> implements BaseService<E, D, ID> {

	 protected final BaseMapper<E, D> mapper;
	    protected final JpaRepository<E, ID> repository;
	    private final Class<E> entityClass;
	    private final Class<D> dtoClass;

	    protected BaseServiceImpl(JpaRepository<E, ID> repository, Class<E> entityClass, Class<D> dtoClass,BaseMapper<E, D> mapper) {
	        this.repository = repository;
	        this.entityClass = entityClass;
	        this.dtoClass = dtoClass;
	        this.mapper = mapper;
	    }

	    @Override
	    public D save(D dto) {

	        E entity = mapper.toEntity(dto);

	        E savedEntity = repository.save(entity);

	        return mapper.toDto(savedEntity);
	    }

	    @Override
	    public D update(ID id, D dto) {

	        E entity = repository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Record not found"));

	        mapper.updateEntity(dto, entity);

	        E updatedEntity = repository.save(entity);

	        return mapper.toDto(updatedEntity);
	    }

	    @Override
	    public D findById(ID id) {

	        E entity = repository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Record not found"));

	        return mapper.toDto(entity);
	    }

	    @Override
	    public List<D> findAll() {

	        return repository.findAll()
	                .stream()
	                .map(mapper::toDto)
	                .toList();
	    }

	    @Override
	    public void delete(ID id) {

	        if (!repository.existsById(id)) {
	            throw new RuntimeException("Record not found");
	        }

	        repository.deleteById(id);
	    }
	
}
