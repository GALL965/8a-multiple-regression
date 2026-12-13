package edu.usbi;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class RegresionMultipleTest {

    @Test
    public void test1Tabla1() {
        double[] w = {345, 168, 94, 187, 621, 255};
        double[] x = {65, 18, 0, 185, 87, 0};
        double[] y = {23, 18, 0, 98, 10, 0};
        double[] z = {31.4, 14.6, 6.4, 28.3, 42.1, 15.3};

        RegresionMultiple res = new RegresionMultiple(w, x, y, z, 185, 150, 45);
        assertEquals(0.56645, res.getBeta0(), 1e-4);
        assertEquals(0.06533, res.getBeta1(), 1e-4);
        assertEquals(0.008719, res.getBeta2(), 1e-5);
        assertEquals(0.15105, res.getBeta3(), 1e-4);
        assertEquals(20.76, res.getProjectedHours(), 1e-2);
        assertEquals(26.89, res.getUpi(), 1e-2);
        assertEquals(14.63, res.getLpi(), 1e-2);
    }

    @Test
    public void test2Tabla3() {
        double[] w = {1142, 863, 1065, 554, 983, 256};
        double[] x = {1060, 995, 3205, 120, 2896, 485};
        double[] y = {325, 98, 23, 0, 120, 88};
        double[] z = {201, 98, 162, 54, 138, 61};

        RegresionMultiple res = new RegresionMultiple(w, x, y, z, 650, 3000, 155);
        assertEquals(6.7013, res.getBeta0(), 1e-3);
        assertEquals(0.0784, res.getBeta1(), 1e-4);
        assertEquals(0.0150, res.getBeta2(), 1e-4);
        assertEquals(0.2461, res.getBeta3(), 1e-4);
        assertEquals(140.9, res.getProjectedHours(), 0.1);
        assertEquals(179.7, res.getUpi(), 0.1);
        assertEquals(102.1, res.getLpi(), 0.1);
    }
}
