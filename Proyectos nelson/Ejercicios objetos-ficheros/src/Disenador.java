public class Disenador extends Empleado{

    private String herramientaDiseno;

    public Disenador(int id, String nombre, int Salario, String herramientaDiseno) {
        super(id, nombre, Salario);
        this.herramientaDiseno = herramientaDiseno;
    }

    public String getHerramientaDiseno() {
        return herramientaDiseno;
    }

    @Override
    public String toString() {
        return "[Diseñador] " + super.toString()
                + " | Herramienta de diseño: " + herramientaDiseno;
    }
}
