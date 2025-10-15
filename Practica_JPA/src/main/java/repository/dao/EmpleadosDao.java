package repository.dao;

import entities.Empleado;
import jakarta.persistence.EntityManager;
import repository.IEmpleados;

import java.util.List;

public class EmpleadosDao implements IEmpleados {
    private final EntityManager em;

    public EmpleadosDao(EntityManager em) {
        this.em = em;
    }

    @Override
    public Empleado guardar(Empleado empleado) {
        em.getTransaction().begin();
        try {
            if (empleado.getId() == null) {
                em.persist(empleado);
                em.getTransaction().commit();
                return empleado;
            } else {
                Empleado merged = em.merge(empleado);
                em.getTransaction().commit();
                return merged;
            }
        } catch (RuntimeException ex) {
            em.getTransaction().rollback();
            throw ex;
        }
    }

    @Override
    public List<Empleado> listar() {
        return em.createQuery("from Empleado", Empleado.class).getResultList();
    }

    @Override
    public Empleado buscarPorId(Long id) {
        return em.find(Empleado.class, id);
    }

    @Override
    public Empleado eliminar(Long id) {
        em.getTransaction().begin();
        try {
            Empleado empleado = em.find(Empleado.class, id);
            if (empleado != null) em.remove(empleado);
            em.getTransaction().commit();
            return empleado;
        } catch (RuntimeException ex) {
            em.getTransaction().rollback();
            throw ex;
        }
    }
}