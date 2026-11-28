public class MetodoEuler {
    public static double evaluarFuncion(double x, double y) {
        return x - y;
    }

    public static double solucionExacta(double x) {
        return x - 1.0 + 2.0 * Math.exp(-x);
    }

    public static void resolver(double h) {
        double x0 = 0.0;
        double y0 = 1.0;
        double xFinal = 0.3;
        int nPasos = (int) Math.round((xFinal - x0) / h);
        double x = x0;
        double y = y0;

        System.out.printf("%nMETODO DE EULER - h = %.2f%n", h);
        System.out.println("n\t x_n\t\t y_n (Euler)\t y exacta\t Error absoluto");
        System.out.println("----------------------------------------------------------------------------");
        System.out.printf("%d\t %.4f\t %.8f\t %.8f\t %.8f%n",
                0, x, y, solucionExacta(x), Math.abs(solucionExacta(x) - y));

        for (int i = 0; i < nPasos; i++) {
            double pendiente = evaluarFuncion(x, y);
            y = y + h * pendiente;
            x = x + h;
            System.out.printf("%d\t %.4f\t %.8f\t %.8f\t %.8f%n",
                    i + 1, x, y, solucionExacta(x),
                    Math.abs(solucionExacta(x) - y));
        }
    }

    public static void main(String[] args) {
        resolver(0.1);
        resolver(0.05);
        resolver(0.01);
    }
}
