public class Persona {
    private String nombre;
    private int edad;
    private String sexo;
    protected String cargo;

    public Persona(String nombre, int edad, String sexo, String cargo) {
        this.nombre = nombre;
        this.edad = edad;
        this.sexo = sexo;
        this.cargo = cargo;

    }

    public String getNombre() {
        return nombre;
    }

    public void mostarInfo(){
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Sexo: " + sexo);
        System.out.println("Cargo: " + cargo);

    }
}
