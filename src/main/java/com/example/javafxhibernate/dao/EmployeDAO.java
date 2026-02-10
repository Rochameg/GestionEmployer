package com.example.javafxhibernate.dao;

import com.example.javafxhibernate.entity.Employe;
import com.example.javafxhibernate.util.HibernateUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

import java.util.ArrayList;
import java.util.List;

public class EmployeDAO {
    

    public List<Employe> findAll() {
        EntityManager em = HibernateUtil.getEntityManager();
        try {
            TypedQuery<Employe> query = em.createQuery("SELECT e FROM Employe e ORDER BY e.id", Employe.class);
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        } finally {
            em.close();
        }
    }
    

    public List<Employe> search(String searchText) {
        if (searchText == null || searchText.trim().isEmpty()) {
            return findAll();
        }
        
        EntityManager em = HibernateUtil.getEntityManager();
        try {
            List<Employe> allEmployes = findAll();
            List<Employe> results = new ArrayList<>();
            
            String searchLower = searchText.toLowerCase().trim();
            
            for (Employe employe : allEmployes) {

                if (employe.getId().toString().contains(searchLower)) {
                    results.add(employe);
                    continue;
                }
                

                if (employe.getName().toLowerCase().contains(searchLower)) {
                    results.add(employe);
                    continue;
                }
                

                if (employe.getNiveau().toString().contains(searchLower)) {
                    results.add(employe);
                    continue;
                }
                

                if (employe.getNiveauLibelle().toLowerCase().contains(searchLower)) {
                    results.add(employe);
                    continue;
                }
            }
            
            return results;
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        } finally {
            em.close();
        }
    }
    
    
    public void save(Employe employe) {
        EntityManager em = HibernateUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(employe);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
    

    public void update(Employe employe) {
        EntityManager em = HibernateUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(employe);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
    

    public void delete(Integer id) {
        EntityManager em = HibernateUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Employe employe = em.find(Employe.class, id);
            if (employe != null) {
                em.remove(employe);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
}
