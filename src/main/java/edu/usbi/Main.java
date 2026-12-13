package edu.usbi;

public class Main {
    public static void main(String[] args) {
        // Test 1: Tabla 1 del PDF (wk=185, xk=150, yk=45)
        double[] w1 = {345, 168, 94, 187, 621, 255};
        double[] x1 = {65, 18, 0, 185, 87, 0};
        double[] y1 = {23, 18, 0, 98, 10, 0};
        double[] z1 = {31.4, 14.6, 6.4, 28.3, 42.1, 15.3};

        imprimir("Test 1 (Tabla 1: wk=185, xk=150, yk=45)",
                new RegresionMultiple(w1, x1, y1, z1, 185, 150, 45));

        // Test 2: Tabla 3 del PDF (wk=650, xk=3000, yk=155)
        double[] w2 = {1142, 863, 1065, 554, 983, 256};
        double[] x2 = {1060, 995, 3205, 120, 2896, 485};
        double[] y2 = {325, 98, 23, 0, 120, 88};
        double[] z2 = {201, 98, 162, 54, 138, 61};

        imprimir("Test 2 (Tabla 3: wk=650, xk=3000, yk=155)",
                new RegresionMultiple(w2, x2, y2, z2, 650, 3000, 155));
    }

    private static void imprimir(String titulo, RegresionMultiple r) {
        System.out.println("==================================================");
        System.out.println(titulo);
        System.out.println("--------------------------------------------------");
        System.out.printf("beta_0          : %.6f%n", r.getBeta0());
        System.out.printf("beta_1          : %.6f%n", r.getBeta1());
        System.out.printf("beta_2          : %.6f%n", r.getBeta2());
        System.out.printf("beta_3          : %.6f%n", r.getBeta3());
        System.out.printf("Projected Hours : %.2f%n", r.getProjectedHours());
        System.out.printf("Range (70%%)     : %.3f%n", r.getRange());
        System.out.printf("UPI (70%%)       : %.2f%n", r.getUpi());
        System.out.printf("LPI (70%%)       : %.2f%n%n", r.getLpi());
    }
}
