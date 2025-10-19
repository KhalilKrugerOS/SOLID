package com.directi.training.isp.exercise_solution;

public class SensingDoor implements SensingDoorInterface {
    private boolean _locked;
    private boolean _opened;

    @Override
    public void lock() {
        _locked = true;
    }

    @Override
    public void unlock() {
        _locked = false;
    }

    @Override
    public void open() {
        if (!_locked) {
            _opened = true;
        }
    }

    @Override
    public void close() {
        _opened = false;
    }

    @Override
    public void proximityCallback() {
        // Sensing logic here
        _opened = true;
    }
}
