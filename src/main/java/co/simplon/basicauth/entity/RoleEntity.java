package co.simplon.basicauth.entity;

import jakarta.annotation.Nonnull;
import jakarta.persistence.*;
import org.springframework.security.core.GrantedAuthority;

@Entity
@Table(name = "role")
public class RoleEntity implements GrantedAuthority {

    @Id
    @Nonnull
    public String authority;

    public RoleEntity() {
    }

    @Override
    public String getAuthority() {
        // permet à Spring Security de connaître le nom correspondant au role
        return this.authority;
    }

    public void setAuthority(String authority) {
        this.authority = authority;
    }
}
