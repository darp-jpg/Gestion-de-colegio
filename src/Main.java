//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
Director director = new Director();
Estudiante e1 = new Estudiante("josue",15,"masculino");
Estudiante e2 = new Estudiante("Maria",18,"femenino");

Profesor p1 = new Profesor("Mariano",27,"masculino");
Profesor p2 = new Profesor("Nancy",25,"Femenino");

director.agregarEstudiante(e1);
director.agregarEstudiante(e2);

director.agregarProfesor(p1);
director.agregarProfesor(p2);

director.buscarPersona("");
director.buscarPersona("Nancy");
director.buscarPersona("Femenino");




    }
}