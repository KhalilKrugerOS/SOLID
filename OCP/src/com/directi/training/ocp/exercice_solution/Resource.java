package com.directi.training.ocp.exercice_solution;

public interface Resource {
    int allocate();
    void free(int resourceId);
}
