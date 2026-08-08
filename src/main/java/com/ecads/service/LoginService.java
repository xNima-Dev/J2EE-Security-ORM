package com.ecads.service;

import com.ecads.entity.User;
import jakarta.enterprise.context.RequestScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.Collections;
import java.util.Optional;
import java.util.Set;

@RequestScoped
public class LoginService {

    @PersistenceContext(unitName = "Security-ORM")
    private EntityManager em;

    public Optional<User> findByEmail(String email) {
        try {
            return Optional.of(em.createNamedQuery("User.findByEmail", User.class)
                    .setParameter("email", email)
                    .getSingleResult());
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    public boolean validate(String email, String password) {
        return findByEmail(email)
                .map(user -> user.getPassword().equals(password))
                .orElse(false);
    }

    public Set<String> getRoles(String email) {
        return findByEmail(email)
                .map(User::getRoles)
                .orElse(Collections.emptySet());
    }


}
