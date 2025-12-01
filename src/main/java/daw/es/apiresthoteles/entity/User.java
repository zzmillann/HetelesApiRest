
  package daw.es.apiresthoteles.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

  @Entity
    @Table(name = "users")
    @Getter
    @Setter
    @AllArgsConstructor
    @Builder
    public class User implements UserDetails {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(name = "username", nullable = false, unique = true)
        private String username;

        @Column(nullable = false)
        private String password;



        // Relación con roles
        @ManyToMany(fetch = FetchType.EAGER)
        @JoinTable(
                name = "users_roles",
                joinColumns = @JoinColumn(name = "user_id"),
                inverseJoinColumns = @JoinColumn(name = "role_id")
        )
        private Set<Role> roles;


        public User() {
            this.roles = new HashSet<>();
        }






      @Override
      public Collection<? extends GrantedAuthority> getAuthorities() {
          return roles.stream()
                  // si en bd el rol no tiene el prefijo ROLE_
                  //.map (rol -> (GrantedAuthority) () -> "ROLE_"+rol.getName())
                  .map(rol -> (GrantedAuthority) rol::getName)
                  .collect(Collectors.toSet());
      }

      /**
       * Indica si la cuenta del usuario ha expirado.
       * Devuelve true si la cuenta no ha expirado.
       */
      @Override
      public boolean isAccountNonExpired() {
          return true;
          // // Devuelve true si la fecha actual es anterior o igual a la de expiración
          //    return !LocalDate.now().isAfter(accountExpirationDate);
      }

      /**
       * Indica si la cuenta del usuario está bloqueada.
       * Devuelve true si la cuenta no está bloqueada.
       */
      @Override
      public boolean isAccountNonLocked() { return true; }

      /**
       * Indica si las credenciales del usuario (contraseña) han expirado.
       * Devuelve true si las credenciales no han expirado.
       */
      @Override
      public boolean isCredentialsNonExpired() { return true; }

      /**
       * Indica si la cuenta del usuario está habilitada.
       * Devuelve true si la cuenta está activa.
       */
      @Override
      public boolean isEnabled() { return true; }

  }





