package edu.usbi;

// Regresion lineal multiple de 3 variables (W, X, Y -> Z) usando Gauss
public class RegresionMultiple {

    private final double beta0;
    private final double beta1;
    private final double beta2;
    private final double beta3;
    private final double projectedHours;
    private final double range;
    private final double upi;
    private final double lpi;

    public RegresionMultiple(double[] w, double[] x, double[] y, double[] z,
                             double wk, double xk, double yk) {
        int n = w.length;
        if (n < 5) {
            throw new IllegalArgumentException("Se necesitan al menos 5 puntos para dof = n - 4 >= 1");
        }

        // Sumatorias para armar la matriz aumentada 4x5
        double sumW = 0, sumX = 0, sumY = 0, sumZ = 0;
        double sumW2 = 0, sumX2 = 0, sumY2 = 0;
        double sumWX = 0, sumWY = 0, sumXY = 0;
        double sumWZ = 0, sumXZ = 0, sumYZ = 0;

        for (int i = 0; i < n; i++) {
            sumW += w[i];
            sumX += x[i];
            sumY += y[i];
            sumZ += z[i];

            sumW2 += w[i] * w[i];
            sumX2 += x[i] * x[i];
            sumY2 += y[i] * y[i];

            sumWX += w[i] * x[i];
            sumWY += w[i] * y[i];
            sumXY += x[i] * y[i];

            sumWZ += w[i] * z[i];
            sumXZ += x[i] * z[i];
            sumYZ += y[i] * z[i];
        }

        double[][] matriz = {
            { n,    sumW,  sumX,  sumY,  sumZ  },
            { sumW, sumW2, sumWX, sumWY, sumWZ },
            { sumX, sumWX, sumX2, sumXY, sumXZ },
            { sumY, sumWY, sumXY, sumY2, sumYZ }
        };

        double[] betas = resolverGauss(matriz);
        this.beta0 = betas[0];
        this.beta1 = betas[1];
        this.beta2 = betas[2];
        this.beta3 = betas[3];

        // Horas proyectadas Zk
        this.projectedHours = beta0 + (wk * beta1) + (xk * beta2) + (yk * beta3);

        // Varianza y desviacion estandar residual con dof = n - 4
        int dof = n - 4;
        double sumaErrores2 = 0.0;
        for (int i = 0; i < n; i++) {
            double estimado = beta0 + (beta1 * w[i]) + (beta2 * x[i]) + (beta3 * y[i]);
            double diff = z[i] - estimado;
            sumaErrores2 += diff * diff;
        }
        double sigma = Math.sqrt(sumaErrores2 / dof);

        // Promedios y sumas de cuadrados respecto a la media
        double wAvg = sumW / n;
        double xAvg = sumX / n;
        double yAvg = sumY / n;

        double ssW = 0.0, ssX = 0.0, ssY = 0.0;
        for (int i = 0; i < n; i++) {
            ssW += Math.pow(w[i] - wAvg, 2);
            ssX += Math.pow(x[i] - xAvg, 2);
            ssY += Math.pow(y[i] - yAvg, 2);
        }

        // t(0.35, dof) usando el buscador del programa 6
        double tCrit = new SimpsonSearch(0.35, dof, 1e-9).computeX();

        double radicando = 1.0 + (1.0 / n)
                + (Math.pow(wk - wAvg, 2) / ssW)
                + (Math.pow(xk - xAvg, 2) / ssX)
                + (Math.pow(yk - yAvg, 2) / ssY);

        this.range = tCrit * sigma * Math.sqrt(radicando);
        this.upi = this.projectedHours + this.range;
        this.lpi = this.projectedHours - this.range;
    }

    // Eliminacion gaussiana con pivoteo parcial y sustitucion hacia atras
    private double[] resolverGauss(double[][] a) {
        int m = a.length;

        for (int i = 0; i < m; i++) {
            // Buscar pivote maximo en columna i
            int maxRow = i;
            for (int k = i + 1; k < m; k++) {
                if (Math.abs(a[k][i]) > Math.abs(a[maxRow][i])) {
                    maxRow = k;
                }
            }

            // Intercambiar filas
            double[] temp = a[i];
            a[i] = a[maxRow];
            a[maxRow] = temp;

            double pivote = a[i][i];
            if (Math.abs(pivote) < 1e-12) {
                throw new ArithmeticException("Sistema singular, no tiene solucion unica");
            }

            // Normalizar fila pivote
            for (int j = i; j <= m; j++) {
                a[i][j] /= pivote;
            }

            // Hacer ceros debajo del pivote
            for (int k = i + 1; k < m; k++) {
                double factor = a[k][i];
                for (int j = i; j <= m; j++) {
                    a[k][j] -= factor * a[i][j];
                }
            }
        }

        // Sustitucion hacia atras
        double[] sol = new double[m];
        for (int i = m - 1; i >= 0; i--) {
            double suma = a[i][m];
            for (int j = i + 1; j < m; j++) {
                suma -= a[i][j] * sol[j];
            }
            sol[i] = suma;
        }
        return sol;
    }

    public double getBeta0() { return beta0; }
    public double getBeta1() { return beta1; }
    public double getBeta2() { return beta2; }
    public double getBeta3() { return beta3; }
    public double getProjectedHours() { return projectedHours; }
    public double getRange() { return range; }
    public double getUpi() { return upi; }
    public double getLpi() { return lpi; }
}
