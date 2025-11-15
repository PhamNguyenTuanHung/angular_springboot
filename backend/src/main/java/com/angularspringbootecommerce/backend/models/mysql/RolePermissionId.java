package com.angularspringbootecommerce.backend.models.mysql;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.Hibernate;

import java.io.Serializable;
import java.util.Objects;

@Getter
@Setter
@Embeddable
public class RolePermissionId implements Serializable {
    private static final long serialVersionUID = 4442683422222937007L;
    @Size(max = 255)
    @NotNull
    @Column(name = "role_name", nullable = false)
    private String roleName;

    @Size(max = 255)
    @NotNull
    @Column(name = "permissions_name", nullable = false)
    private String permissionsName;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        RolePermissionId entity = (RolePermissionId) o;
        return Objects.equals(this.roleName, entity.roleName) &&
                Objects.equals(this.permissionsName, entity.permissionsName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(roleName, permissionsName);
    }

}