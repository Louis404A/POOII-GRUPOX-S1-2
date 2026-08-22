package actividad.pkg2;

public class Punto {

    private double x;
    private double y;

    // Constructor sin parámetros
    public Punto() {
        this.x = 0;
        this.y = 0;
    }

    // Constructor con parámetros
    public Punto(double coordenaX, double coordenaY) {
        this.x = coordenaX;
        this.y = coordenaY;
    }

    // Getter de x
    public double getX() {
        return x;
    }

    // Setter de x
    public void setX(double x) {
        this.x = x;
    }

    // Getter de y
    public double getY() {
        return y;
    }

    // Setter de y
    public void setY(double y) {
        this.y = y;
    }

    // Método toString
    @Override
    public String toString() {
        return "El punto tiene las siguientes coordenadas: "
                + x + "," + y;
    }

    // Calcular distancia sin parámetros
    public double calcularDistancia() {
        return calcularDistancia(new Punto());
    }

    // Calcular distancia con otro punto
    public double calcularDistancia(Punto punto) {
        double dx = this.x - punto.x;
        double dy = this.y - punto.y;

        return Math.sqrt(dx * dx + dy * dy);
    }
}