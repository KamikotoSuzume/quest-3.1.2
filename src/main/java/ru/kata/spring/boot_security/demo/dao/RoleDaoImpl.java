package ru.kata.spring.boot_security.demo.dao;

import org.springframework.stereotype.Repository;
import ru.kata.spring.boot_security.demo.models.Role;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.Optional;

@Repository
public class RoleDaoImpl implements RoleDao {

    @PersistenceContext
    private EntityManager entityManager;

    public RoleDaoImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public Optional<Role> findByName(String roleName) {
        String name = roleName.toLowerCase();
        return entityManager.createQuery("SELECT r FROM Role r  WHERE r.name = :name", Role.class)
                .setParameter("name", name).getResultList().stream().findFirst();
    }

    @Override
    public void save(Role role) {
        entityManager.persist(role);
    }
}
