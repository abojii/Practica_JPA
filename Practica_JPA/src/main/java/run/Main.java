package run;

import config.JPAUtil;
import entities.Cargo;
import entities.Empleado;
import jakarta.persistence.EntityManager;
import repository.dao.CargosDao;
import repository.dao.EmpleadosDao;
import service.EmpleadoService;

public class Main {
    public static void main(String[] args) {
        EntityManager em = JPAUtil.em();
        try {
            var cargoDao = new CargosDao(em);
            var empDao   = new EmpleadosDao(em);
            var svc      = new EmpleadoService(em);

            Empleado ana = empDao.guardar(new Empleado("Ana López", "001-010101-0001X"));
            Cargo dev    = cargoDao.guardar(new Cargo("Desarrollador", "Backend"));
            Cargo qa     = cargoDao.guardar(new Cargo("QA", "Pruebas"));

            svc.asignarCargo(ana.getId(), dev.getId());
            svc.asignarCargo(ana.getId(), qa.getId());

            System.out.println("Antes de remover:");
            empDao.listar().forEach(e ->
                    System.out.println(e.getNombre() + " -> " + e.getCargos().stream().map(Cargo::getNombre).toList())
            );

            svc.removerCargo(ana.getId(), dev.getId());
            System.out.println("Después de remover 'Desarrollador':");
            empDao.listar().forEach(e ->
                    System.out.println(e.getNombre() + " -> " + e.getCargos().stream().map(Cargo::getNombre).toList())
            );

        } finally {
            em.close();
            JPAUtil.shutdown(); // ahora sí existe
        }
    }
}