package com.production_backend_starter.component;

import com.production_backend_starter.entity.Permission;
import com.production_backend_starter.entity.Role;
import com.production_backend_starter.entity.User;
import com.production_backend_starter.entity.enums.GenderEnum;
import com.production_backend_starter.entity.enums.UserType;
import com.production_backend_starter.repository.PermissionRepository;
import com.production_backend_starter.repository.RoleRepository;
import com.production_backend_starter.repository.UserRepository;
import com.production_backend_starter.utill.AppConstants;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Date;
import java.util.List;
import java.util.Set;


@Component
@RequiredArgsConstructor
@Slf4j
public class DataLoader implements CommandLineRunner {

    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepo;
    private final PermissionRepository permissionRepo;
    private final RoleRepository roleRepo;

    @Value("${spring.sql.init.mode}")
    private String mode;
    private static final List<Permission> permissions = List.of(
            new Permission("create.permission", "Create Permission"),
            new Permission("update.permission", "Update Permission"),
            new Permission("delete.permission", "Delete Permission"),
            new Permission("get.by.id.permission", "Get By Id Permission"),
            new Permission("get.pageable.permission", "Get Pageable Permission"),
            new Permission("get.all.permission", "Get All Permission"),

            new Permission("create.role", "Create Role"),
            new Permission("update.role", "Update Role"),
            new Permission("delete.role", "Delete Role"),
            new Permission("get.by.id.role", "Get By Id Role"),
            new Permission("get.pageable.role", "Get Pageable Role"),
            new Permission("get.all.role", "Get All Role"),

            new Permission("create.user", "Create User"),
            new Permission("update.user", "Update User"),
            new Permission("delete.user", "Delete User"),
            new Permission("get.by.id.user", "Get By Id User"),
            new Permission("get.pageable.user", "Get Pageable User"),

            new Permission("create.region", "Create Region"),
            new Permission("update.region", "Update Region"),
            new Permission("delete.region", "Delete Region"),
            new Permission("get.pageable.region", "Get Pageable Region"),

            new Permission("create.district", "Create District"),
            new Permission("update.district", "Update District"),
            new Permission("delete.district", "Delete District"),
            new Permission("get.pageable.district", "Get Pageable District"),

            new Permission("upload.file", "Upload File"),
            new Permission("delete.file", "Delete and Remove File")
    );

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void run(String... args) throws Exception {

        log.info("Application is running with mode: " + mode);
        savePermissions();

        if (mode.equals("always")) {
            Role roleForSuperAdmin = new Role("full.permission.for.super.admin", "Role for Super Admin", permissionRepo.findAllByDeletedFalse());
            Role superAdminRole = roleRepo.save(roleForSuperAdmin);

            User superAdmin = new User(
                    "admin",
                    passwordEncoder.encode("admin123"),
                    "Super Admin",
                    new Date(System.currentTimeMillis()),
                    GenderEnum.MALE,
                    Set.of(superAdminRole),
                    UserType.SUPER_ADMIN,
                    AppConstants.DEFAULT_LANGUAGE);
            userRepo.save(superAdmin);
        }
    }

    private void savePermissions() {
        permissions.forEach(permission -> {
            permissionRepo.findByCode(permission.getCode()).orElseGet(() -> {
                log.info("Saving permission with code: {}", permission.getCode());
                return permissionRepo.save(new Permission(permission.getCode(), permission.getName()));
            });
        });
    }
}
