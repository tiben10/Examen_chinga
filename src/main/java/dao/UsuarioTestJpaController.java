/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import dao.exceptions.NonexistentEntityException;
import dao.exceptions.PreexistingEntityException;
import dto.UsuarioTest;
import java.io.Serializable;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Query;
import javax.persistence.EntityNotFoundException;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

/**
 *
 * @author Carlos
 */
public class UsuarioTestJpaController implements Serializable {

    public UsuarioTestJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(UsuarioTest usuarioTest) throws PreexistingEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            em.persist(usuarioTest);
            em.getTransaction().commit();
        } catch (Exception ex) {
            if (findUsuarioTest(usuarioTest.getCodiUsua()) != null) {
                throw new PreexistingEntityException("UsuarioTest " + usuarioTest + " already exists.", ex);
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(UsuarioTest usuarioTest) throws NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            usuarioTest = em.merge(usuarioTest);
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                Integer id = usuarioTest.getCodiUsua();
                if (findUsuarioTest(id) == null) {
                    throw new NonexistentEntityException("The usuarioTest with id " + id + " no longer exists.");
                }
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void destroy(Integer id) throws NonexistentEntityException {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            UsuarioTest usuarioTest;
            try {
                usuarioTest = em.getReference(UsuarioTest.class, id);
                usuarioTest.getCodiUsua();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The usuarioTest with id " + id + " no longer exists.", enfe);
            }
            em.remove(usuarioTest);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<UsuarioTest> findUsuarioTestEntities() {
        return findUsuarioTestEntities(true, -1, -1);
    }

    public List<UsuarioTest> findUsuarioTestEntities(int maxResults, int firstResult) {
        return findUsuarioTestEntities(false, maxResults, firstResult);
    }

    private List<UsuarioTest> findUsuarioTestEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(UsuarioTest.class));
            Query q = em.createQuery(cq);
            if (!all) {
                q.setMaxResults(maxResults);
                q.setFirstResult(firstResult);
            }
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    public UsuarioTest findUsuarioTest(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(UsuarioTest.class, id);
        } finally {
            em.close();
        }
    }

    public int getUsuarioTestCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<UsuarioTest> rt = cq.from(UsuarioTest.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }

    public UsuarioTest validar(String usuario, String password) {
        EntityManager em = getEntityManager();
        try {
            String jpql = "SELECT u FROM UsuarioTest u WHERE u.nombUsua = :usuario AND u.passUsua = :password";

            Query query = em.createQuery(jpql);
            query.setParameter("usuario", usuario);
            query.setParameter("password", password);

            List<UsuarioTest> lista = query.getResultList();

            if (lista.isEmpty()) {
                return null;
            } else {
                return lista.get(0);
            }

        } finally {
            em.close();
        }
    }

}
