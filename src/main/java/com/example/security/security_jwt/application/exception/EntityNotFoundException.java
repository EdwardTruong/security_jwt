package com.example.security.security_jwt.exception;

public class EntityNotFoundException extends RuntimeException {
    public EntityNotFoundException(Class<?> entityClass, Object id) {
        super(entityClass.getSimpleName() + " with id " + id + " not found");
    }

    public EntityNotFoundException(String entity, Object id) {
        super(entity + " with id " + id + " not found");
    }
}
