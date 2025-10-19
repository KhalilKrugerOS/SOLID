package com.directi.training.ocp.exercice_solution;

public class TimeSlot implements Resource {
    @Override
    public int allocate() {
        int id = findFreeTimeSlot();
        markTimeSlotBusy(id);
        return id;
    }

    @Override
    public void free(int resourceId) {
        markTimeSlotFree(resourceId);
    }

    private int findFreeTimeSlot() {
        // Dummy implementation
        return 0;
    }

    private void markTimeSlotBusy(int resourceId) {
        // Dummy implementation
    }

    private void markTimeSlotFree(int resourceId) {
        // Dummy implementation
    }
}
