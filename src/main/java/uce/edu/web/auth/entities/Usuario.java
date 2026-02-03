package uce.edu.web.auth.entities;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "usuario")
public class Usuario extends PanacheEntity {
    @Column(unique = true, nullable = false)
    public String username;

    @Column(nullable = false)
    public String password;  // Hasheado con BCrypt

    @Column(nullable = false)
    public String rol;  // ej. "admin"
}