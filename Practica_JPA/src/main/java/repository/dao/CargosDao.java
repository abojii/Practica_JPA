package repository.dao;
import entities.Cargo;
import jakarta.persistence.EntityManager;
import repository.ICargos;

import java.util.List;


public class CargosDao implements ICargos {
    private final EntityManager em;

    public CargosDao(EntityManager em) {
        this.em = em;
    }

    @Override
    public Cargo guardar(Cargo cargo) {
        em.getTransaction().begin();
        try {
            if (cargo.getId() == null) {
                em.persist(cargo);
                em.getTransaction().commit();
                return cargo;
            } else {
                Cargo merged = em.merge(cargo);
                em.getTransaction().commit();
                return merged;
            }
        } catch (RuntimeException ex) {
            em.getTransaction().rollback();
            throw ex;
        }
    }

    @Override
    public List<Cargo> listar() {
        return em.createQuery("from Cargo", Cargo.class).getResultList();
    }

    @Override
    public Cargo buscarPorId(Long id) {
        return em.find(Cargo.class, id);
    }

    @Override
    public Cargo eliminar(Long id) {
        em.getTransaction().begin();
        try {
            Cargo cargo = em.find(Cargo.class, id);
            if (cargo != null) em.remove(cargo);
            em.getTransaction().commit();
            return cargo; // devuelve el eliminado (o null si no existía)
        } catch (RuntimeException ex) {
            em.getTransaction().rollback();
            throw ex;
        }
    }

}
