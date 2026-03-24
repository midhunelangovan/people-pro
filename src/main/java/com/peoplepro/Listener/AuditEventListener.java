package com.peoplepro.Listener;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.peoplepro.CustomAnnotation.Audiatable;
import com.peoplepro.Entity.AuditEntity;
import com.peoplepro.Repository.AuditRepository;
import jakarta.persistence.PostUpdate;
import jakarta.persistence.PrePersist;

import java.time.ZonedDateTime;
public class AuditEventListener {

    private final AuditRepository auditRepository;

    public AuditEventListener(AuditRepository auditRepository) {
        this.auditRepository = auditRepository;
    }

    @PrePersist
    public void prePersist(Object entity) {
        if (hasAuditAnnotation(entity)) {
            AuditEntity audit = new AuditEntity();

            // Entity info
            audit.setEntityName(entity.getClass().getSimpleName());
            audit.setEntityId(getEntityId(entity));

            // Values
            audit.setOldValue(null);
            audit.setNewValue(toJson(entity));
            audit.setEntityAction("CREATE");

            ZonedDateTime now = ZonedDateTime.now();
            audit.setCreatedDate(now);
            audit.setModifiedDate(now);

            // Insert audit row without triggering JPA flush
            insertAuditRow(audit);
        }
    }

    @PostUpdate
    public void postUpdate(Object entity) {
        if (hasAuditAnnotation(entity)) {
            AuditEntity audit = new AuditEntity();

            audit.setEntityName(entity.getClass().getSimpleName());
            audit.setEntityId(getEntityId(entity));

            // For UPDATE, you'd store only changed fields or both old/new
            audit.setEntityAction("UPDATE");
//            audit.setOldValue(getOldValues(entity)); // Implement via @PostLoad snapshot or Hibernate Interceptor
            audit.setNewValue(toJson(entity));

            ZonedDateTime now = ZonedDateTime.now();
            audit.setCreatedDate(now);
            audit.setModifiedDate(now);

            insertAuditRow(audit);
        }
    }

    private boolean hasAuditAnnotation(Object entity) {
        return entity.getClass().isAnnotationPresent(Audiatable.class);
    }

    private Long getEntityId(Object entity) {
        try {
            Object id = entity.getClass().getMethod("getId").invoke(entity);
            return id != null ? Long.valueOf(id.toString()) : null;
        } catch (Exception e) {
            return null;
        }
    }

    private String toJson(Object obj) {
        try {
            return new ObjectMapper().writeValueAsString(obj);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    private void insertAuditRow(AuditEntity audit) {
        // Use plain JDBC insert here instead of repo.save()
        auditRepository.save(audit);
    }
}
