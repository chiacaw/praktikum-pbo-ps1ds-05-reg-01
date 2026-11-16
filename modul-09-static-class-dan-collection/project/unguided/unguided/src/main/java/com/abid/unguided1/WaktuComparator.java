package com.abid.unguided1;

import java.util.Comparator;

public class WaktuComparator implements Comparator<ModelExperiment> {

    @Override
    public int compare(ModelExperiment m1, ModelExperiment m2) {
        return Integer.compare(
                m1.getWaktuTraining(),
                m2.getWaktuTraining()
        );
    }
}
