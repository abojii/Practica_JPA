package entities;
import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;
import lombok.Getter;
import lombok.Setter;
@Getter @Setter
@Entity
@Table(name = "cargos")
public class Cargo {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, unique=true, length=80)
    private String nombre;

    @Column(length=255)
    private String descripcion;

    @ManyToMany(mappedBy="cargos")
    private Set<Empleado> empleados = new HashSet<>();

    public Cargo(){}
    public Cargo(String nombre, String descripcion){
        this.nombre=nombre; this.descripcion=descripcion;
    }


}
