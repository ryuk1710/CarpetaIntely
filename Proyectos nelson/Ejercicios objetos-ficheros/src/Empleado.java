public class Empleado {

    private int id;
    private String nombre;
    private int Salario;

    public Empleado (int id, String nombre, int Salario){
        this.id = id;
        this.nombre = nombre;
        this.Salario= Salario;

    }
    @Override
    public String toString() {
        return "ID: " + id + " | Nombre: " + nombre + " | Salario: " + Salario;
    }
    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public int getSalario() {
        return Salario;
    }
}
