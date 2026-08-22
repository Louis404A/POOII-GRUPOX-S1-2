package actividad.pkg2;

public abstract class FiguraGeometrica {

    private String nombre;

    // Constructor sin parámetros
    public FiguraGeometrica() {
        this.nombre = "";
    }

    // Constructor con parámetros
    public FiguraGeometrica(String nombre) {
        this.nombre = nombre;
    }

    // Getter
    public String getNombre() {
        return nombre;
    }

    // Setter
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Métodos abstractos
    public abstract double calcularArea();

    public abstract boolean esRegular();
}