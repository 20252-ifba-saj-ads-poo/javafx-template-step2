package br.edu.ifba.saj.fwads.service;

import br.edu.ifba.saj.fwads.model.AbstractEntity;
import br.edu.ifba.saj.fwads.repository.Repository;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class Service<T extends AbstractEntity> {
    private ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
    private Validator validator = factory.getValidator();

    private Repository<T> repository;

    private final Class<T> entityClass;

    public Service(Class<T> entityClass) {
        this.entityClass = entityClass;
        repository = new Repository<>(this.entityClass);
    }

    public List<T> findAll() {
        return repository.findAll();
    }

    public List<T> findByMap(Map<String, Object> param) {
        return repository.findByMap(param);
    }

    public T create(T entity) {
        Set<ConstraintViolation<T>> violations = validator.validate(entity);
        if (!violations.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (ConstraintViolation<T> violation : violations) {
                sb.append(violation.getPropertyPath())
                        .append(": ")
                        .append(violation.getMessage())
                        .append("\n");
            }
            throw new IllegalArgumentException(sb.toString());
        }
        return repository.create(entity);
    }

    public T read(T entity) {
        return repository.read(entity);
    }

    public T update(T entity) {
        return repository.update(entity);
    }

    public void delete(T entity) {
        repository.delete(entity);
    }

    public Long count() {
        return repository.count();
    }

}