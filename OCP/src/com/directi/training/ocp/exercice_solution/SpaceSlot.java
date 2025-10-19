package com.directi.training.ocp.exercice_solution;

public class SpaceSlot implements Resource {
    @Override
    public int allocate() {
        int id = findFreeSpaceSlot();
        markSpaceSlotBusy(id);
        return id;
    }

    @Override
    public void free(int resourceId) {
        markSpaceSlotFree(resourceId);
    }

    private int findFreeSpaceSlot() {
        // Dummy implementation
        return 0;
    }

    private void markSpaceSlotBusy(int resourceId) {
        // Dummy implementation
    }

    private void markSpaceSlotFree(int resourceId) {
        // Dummy implementation
    }
}
