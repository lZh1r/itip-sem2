package org.example.springlab4.repository;


import org.example.springlab4.model.entity.User;
import org.example.springlab4.model.enums.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

    @Query("""
            select u
            from User u
            where u.role = :role
            """)
    List<User> getByUserRole(UserRole role);
}
