package actividad.pkg2;

public class Actividad2 {

    public static void main(String[] args) {

        // Crear tres puntos
        Punto punto1 = new Punto(0, 0);
        Punto punto2 = new Punto(4, 0);
        Punto punto3 = new Punto(2, 3);

        // Crear un triángulo
        Triangulo triangulo = new Triangulo(
                "Mi Triangulo",
                punto1,
                punto2,
                punto3
        );

        // Mostrar información del triángulo
        System.out.println(triangulo);

        // Calcular área
        System.out.println("Area del triangulo: "
                + triangulo.calcularArea());

        // Verificar si es regular
        System.out.println("¿Es regular?: "
                + triangulo.esRegular());

        // Utilizar SuperficiePlana
        SuperficiePlana superficie = new SuperficiePlana();

        System.out.println("Area mediante SuperficiePlana: "
                + superficie.obtenerArea(triangulo));
    }
}