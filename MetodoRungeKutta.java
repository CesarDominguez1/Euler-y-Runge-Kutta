public class MetodoRungeKutta {
    public static double evaluarFuncion(double x, double y) {
        return x + y;
    }

    public static double solucionExacta(double x) {
        return 2.0 * Math.exp(x) - x - 1.0;
    }

    public static void resolver(double h) {
        double x0 = 0.0;
        double y0 = 1.0;
        double xFinal = 0.3;
        int nPasos = (int) Math.round((xFinal - x0) / h);
        double x = x0;
        double y = y0;

        System.out.printf("%nMETODO RUNGE-KUTTA DE CUARTO ORDEN - h = %.2f%n", h);
        System.out.println("n\t x_n\t\t y_n (RK4)\t y exacta\t Error absoluto");
        System.out.println("----------------------------------------------------------------------------");
        System.out.printf("%d\t %.4f\t %.8f\t %.8f\t %.8f%n",
                0, x, y, solucionExacta(x), Math.abs(solucionExacta(x) - y));

        for (int i = 0; i < nPasos; i++) {
            double k1 = evaluarFuncion(x, y);
            double k2 = evaluarFuncion(x + h / 2.0, y + h * k1 / 2.0);
            double k3 = evaluarFuncion(x + h / 2.0, y + h * k2 / 2.0);
            double k4 = evaluarFuncion(x + h, y + h * k3);

            y = y + (h / 6.0) * (k1 + 2.0 * k2 + 2.0 * k3 + k4);
            x = x + h;

            System.out.printf("%d\t %.4f\t %.8f\t %.8f\t %.8f%n",
                    i + 1, x, y, solucionExacta(x),
                    Math.abs(solucionExacta(x) - y));
        }
    }

    public static void main(String[] args) {
        resolver(0.1);
    }
}
