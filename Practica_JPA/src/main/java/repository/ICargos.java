package repository;
import entities.Cargo;
import java.util.List;

public interface ICargos {
    Cargo guardar(Cargo cargo);
    Cargo buscarPorId(Long id);
    Cargo eliminar(Long id);
    List<Cargo> listar();
}
