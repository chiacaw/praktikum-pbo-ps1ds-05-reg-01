package com.abid.unguided1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<ModelExperiment> daftarModel = new ArrayList<>();

        daftarModel.add(new ModelExperiment("Logistic Regression", 0.82, 12));
        daftarModel.add(new ModelExperiment("Random Forest", 0.91, 45));
        daftarModel.add(new ModelExperiment("SVM", 0.87, 60));
        daftarModel.add(new ModelExperiment("KNN", 0.79, 5));
        daftarModel.add(new ModelExperiment("Decision Tree", 0.84, 8));

        System.out.println("Jumlah eksperimen: "
                + ModelExperiment.getJumlahEksperimen());

        Collections.sort(daftarModel);

        System.out.println("\nSorted by akurasi");
        for (ModelExperiment model : daftarModel) {
            System.out.println(model);
        }

        daftarModel.sort(new WaktuComparator());

        System.out.println("\nSorted by waktu training");
        for (ModelExperiment model : daftarModel) {
            System.out.println(model);
        }

        System.out.println("\nModel dengan akurasi minimal 0.85");
        daftarModel.stream()
                .filter(model -> model.getAkurasi() >= 0.85)
                .forEach(System.out::println);

        System.out.println("\nPencarian model KNN");
        ModelExperiment hasil = daftarModel.stream()
                .filter(model -> model.getNamaModel().equals("KNN"))
                .findFirst()
                .orElse(null);

        System.out.println(hasil);
    }
}