package com.production_backend_starter.entity;

import com.production_backend_starter.entity.base.AbsEntityLong;
import com.production_backend_starter.entity.enums.GenderEnum;
import com.production_backend_starter.entity.enums.UserType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.sql.Date;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "auth_users")
public class User extends AbsEntityLong implements UserDetails {

    private String username;

    private String password;

    private String fullName;

    private Date birthDate;

    private String locale;

    @Enumerated(EnumType.STRING)
    private GenderEnum gender;

    @ManyToMany(fetch = FetchType.EAGER)
    private Set<Role> roles;

    @ManyToMany(fetch = FetchType.EAGER)
    private Set<Permission> permissions;

    @Enumerated(EnumType.STRING)
    private UserType userType;

    private boolean accountNonLocked = true;

    private boolean accountNonExpired = true;

    private boolean credentialsNonExpired = true;

    private boolean enabled = true;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        Set<GrantedAuthority> authorities = new HashSet<>();

        this.roles.forEach(role -> {
            authorities.addAll(role.getPermissions());
        });
        authorities.addAll(this.permissions);

        return authorities;
    }

    public User(String username, String password, String fullName, Date birthDate, GenderEnum gender, Set<Role> roles, UserType userType, String locale) {
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.birthDate = birthDate;
        this.gender = gender;
        this.roles = roles;
        this.userType = userType;
        this.locale = locale;
    }

    public Set<Permission> getAllPermissions() {
        Set<Permission> allPermissions = new HashSet<>();

        if (this.roles != null) {
            for (Role role : this.roles) {
                if (role.getPermissions() != null) {
                    allPermissions.addAll(role.getPermissions());
                }
            }
        }
        if (this.permissions != null) {
            allPermissions.addAll(this.permissions);
        }

        return allPermissions;
    }
}