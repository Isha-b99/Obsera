package com.project.enums;

import java.util.Set;

public enum Role {
    USER(Set.of(Permission.BUCKET_CREATE,Permission.BUCKET_READ,Permission.BUCKET_PUT,
            Permission.BUCKET_DELETE,Permission.OBJECT_CREATE,Permission.OBJECT_READ,Permission.OBJECT_PUT,
            Permission.OBJECT_DELETE));

    private final Set<Permission> permissionsSet;

    Role(Set<Permission> permissionsSet) {
        this.permissionsSet = permissionsSet;
    }

    public Set<Permission> getPermissionsSet() {
        return permissionsSet;
    }
}
