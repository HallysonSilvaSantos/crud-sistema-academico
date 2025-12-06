package org.crudsistemaacademico.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.crudsistemaacademico.util.JPAUtil;

import java.util.List;

public class GenericDAO<T> {

    private final Class<T> clazz;

    public GenericDAO(Class<T> clazz) {
        this.clazz = clazz;
    }

    public void create(T obj) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(obj);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public void update(T obj) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(obj);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public void delete(T obj) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            obj = em.merge(obj);
            em.remove(obj);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public T findById(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(clazz, id);
        } finally {
            em.close();
        }
    }

    public List<T> findAll() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            String jpql = "SELECT e FROM " + clazz.getSimpleName() + " e";
            TypedQuery<T> query = em.createQuery(jpql, clazz);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
}
