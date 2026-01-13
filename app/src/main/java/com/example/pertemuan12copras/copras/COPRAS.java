package com.example.pertemuan12copras.copras;

import com.example.pertemuan12copras.model.Alternatif;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class COPRAS {
    public static Map<String, Double>
    hitungCOPRAS(List<Alternatif> alternatifList, double[]
            bobot, boolean[] isBenefit) {
        int n = alternatifList.size();
        int m = 8;
        double[][] matrix = new double[n][m];

        for (int i = 0; i < n; i++) {
            matrix[i] =
                    alternatifList.get(i).getKriteria();
        }

        double[] sumCol = new double[m];
        for (int j = 0; j < m; j++)
            for (int i = 0; i < n; i++)
                sumCol[j] += matrix[i][j];

        double[][] norm = new double[n][m];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                norm[i][j] = matrix[i][j] / sumCol[j];

        double[][] W = new double[n][m];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                W[i][j] = norm[i][j] * bobot[j];

        double[] Splus = new double[n];
        double[] Smin = new double[n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (isBenefit[j]) {
                    Splus[i] += W[i][j];
                } else {
                    Smin[i] += W[i][j];
                }
            }
        }

        double sumSmin = 0;
        for (double v : Smin) sumSmin += v;

        double[] Q = new double[n];
        for (int i = 0; i < n; i++) {
            Q[i] = Splus[i] + (Smin[i] * (sumSmin /
                    Smin[i]));
        }

        Map<String, Double> hasil = new HashMap<>();
        for (int i = 0; i < n; i++) {
            hasil.put(alternatifList.get(i).getNama(),
                    Q[i]);
        }
        return hasil;
    }
}
