package com.production_backend_starter.entity;

import com.production_backend_starter.entity.base.AbsEntityLong;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "permissions")
public class Permission extends AbsEntityLong implements GrantedAuthority {

    @Column(nullable = false)
    private String code;

    @Column(nullable = false)
    private String name;

    @Override
    public String getAuthority() {
        return this.code;
    }
}
