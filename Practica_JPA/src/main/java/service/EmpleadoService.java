package service;

import entities.Cargo;
import entities.Empleado;
import jakarta.persistence.EntityManager;

public class EmpleadoService {
    private final EntityManager em;

    public EmpleadoService(EntityManager em) { this.em = em; }

    public void asignarCargo(Long empleadoId, Long cargoId) {
        em.getTransaction().begin();
        try {
            Empleado e = em.find(Empleado.class, empleadoId);
            Cargo c    = em.find(Cargo.class, cargoId);
            if (e == null || c == null) throw new IllegalArgumentException("Empleado o Cargo no existe");
            e.getCargos().add(c); // lado propietario está en Empleado
            em.getTransaction().commit();
        } catch (RuntimeException ex) {
            em.getTransaction().rollback();
            throw ex;
        }
    }

    public void removerCargo(Long empleadoId, Long cargoId) {
        em.getTransaction().begin();
        try {
            Empleado e = em.find(Empleado.class, empleadoId);
            Cargo c    = em.find(Cargo.class, cargoId);
            if (e == null || c == null) throw new IllegalArgumentException("Empleado o Cargo no existe");
            e.getCargos().remove(c);
            em.getTransaction().commit();
        } catch (RuntimeException ex) {
            em.getTransaction().rollback();
            throw ex;
        }
    }
}