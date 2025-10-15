package entities;
import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;
import lombok.Getter;
import lombok.Setter;
@Getter @Setter
@Entity
@Table(name = "empleados")
public class Empleado {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, length=120)
    private String nombre;

    @Column(nullable=false, unique=true, length=20)
    private String cedula;

    @ManyToMany
    @JoinTable(name="empleado_cargo",
            joinColumns=@JoinColumn(name="empleado_id"),
            inverseJoinColumns=@JoinColumn(name="cargo_id"))
    private Set<Cargo> cargos = new HashSet<>();

    public Empleado() {}
    public Empleado(String nombre, String cedula){ this.nombre=nombre; this.cedula=cedula; }

    // helpers
    public void asignarCargo(Cargo c){ cargos.add(c); }
    public void removerCargo(Cargo c){ cargos.remove(c); }
}
