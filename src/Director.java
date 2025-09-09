import java.util.ArrayList;
import java.util.List;

public class Director {
    private List<Persona> personas;
    public Director() {
        personas = new ArrayList<>();
    }
    public void agregarEstudiante(Estudiante e) {
        personas.add(e);
    }
    public void agregarProfesor(Profesor p) {
        personas.add(p);
    }
    public void buscarPersona(String nombre) {
        for (Persona p : personas) {
             if (p.getNombre().equals(nombre)) {
                 System.out.println("Persona encontrado");
                 p.mostarInfo();
                 return;
             }
        }
        System.out.println("Persona no encontrada");
    }
}
