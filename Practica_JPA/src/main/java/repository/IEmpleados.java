package repository;
import entities.Empleado;
import java.util.List;

public interface IEmpleados {
    Empleado guardar(Empleado empleado);
    Empleado buscarPorId(Long id);
    Empleado eliminar(Long id);
    List<Empleado> listar();
}
