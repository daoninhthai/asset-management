package com.nashtech.assetmanagementwebservice.config;

import com.nashtech.assetmanagementwebservice.service.AuditLogService;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AuditAspect {

    private final AuditLogService auditLogService;
    private static final Logger logger = LoggerFactory.getLogger(AuditAspect.class);

    @Autowired
    public AuditAspect(AuditLogService auditLogService) {
        this.auditLogService = auditLogService;
    }

    @Around("execution(* com.nashtech.assetmanagementwebservice.service.impl.*.create*(..)) || " +
            "execution(* com.nashtech.assetmanagementwebservice.service.impl.*.update*(..)) || " +
            "execution(* com.nashtech.assetmanagementwebservice.service.impl.*.delete*(..)) || " +
            "execution(* com.nashtech.assetmanagementwebservice.service.impl.*.edit*(..))")
    public Object auditServiceMethods(ProceedingJoinPoint joinPoint) throws Throwable {
        String methodName = joinPoint.getSignature().getName();
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String performer = getCurrentUsername();

        String action = "UPDATE";
        if (methodName.startsWith("create") || methodName.startsWith("save")) {
            action = "CREATE";
        } else if (methodName.startsWith("delete") || methodName.startsWith("remove")) {
            action = "DELETE";
        }

        logger.info("Audit: " + performer + " performing " + action + " via " + className + "." + methodName);

        Object result = joinPoint.proceed();

        try {
            String entityType = className.replace("ServiceImpl", "");
            Long entityId = extractEntityId(result);
            String description = performer + " performed " + action + " on " + entityType;
            auditLogService.log(entityType, entityId, action, performer, null, null, description);
        } catch (Exception e) {
            logger.warn("Failed to create audit log: " + e.getMessage());
        }

        return result;
    }

    private String getCurrentUsername() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.isAuthenticated()) {
            return authentication.getName();
        }
        return "SYSTEM";
    }

    private Long extractEntityId(Object result) {
        if (result == null) {
            return 0L;
        }
        try {
            java.lang.reflect.Method getIdMethod = result.getClass().getMethod("getId");
            Object id = getIdMethod.invoke(result);
            if (id instanceof Long) {
                return (Long) id;
            } else if (id instanceof Integer) {
                return ((Integer) id).longValue();
            }
        } catch (Exception e) {
            logger.debug("Could not extract entity id from result: " + e.getMessage());
        }
        return 0L;
    }
}
