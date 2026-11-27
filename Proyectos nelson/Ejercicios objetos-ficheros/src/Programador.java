public class Programador extends Empleado{
    private String lenguajePrincipal;

    public Programador(int id, String nombre, int Salario, String lenguajePrincipal) {
        super(id, nombre, Salario);
        this.lenguajePrincipal = lenguajePrincipal;
    }

    public String getLenguajePrincipal() {
        return lenguajePrincipal;
    }

    @Override
    public String toString() {
        return "[Programador] " + super.toString()
                + " | Lenguaje principal: " + lenguajePrincipal;
    }
}
