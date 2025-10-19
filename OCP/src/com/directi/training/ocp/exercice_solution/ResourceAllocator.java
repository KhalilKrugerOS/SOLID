package com.directi.training.ocp.exercice_solution;

public class ResourceAllocator {
    public int allocate(Resource resource) {
        return resource.allocate();
    }

    public void free(Resource resource, int resourceId) {
        resource.free(resourceId);
    }

    public static void main(String[] args) {
        ResourceAllocator allocator = new ResourceAllocator();
        Resource timeSlot = new TimeSlot();
        Resource spaceSlot = new SpaceSlot();

        int timeId = allocator.allocate(timeSlot);
        int spaceId = allocator.allocate(spaceSlot);

        allocator.free(timeSlot, timeId);
        allocator.free(spaceSlot, spaceId);
    }
}
