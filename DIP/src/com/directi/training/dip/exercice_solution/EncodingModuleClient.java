package com.directi.training.dip.exercice_solution;

public class EncodingModuleClient {
    private final EncodingModuleInterface encodingModule;

    public EncodingModuleClient(EncodingModuleInterface encodingModule) {
        this.encodingModule = encodingModule;
    }

    public void process(String data) {
        encodingModule.encode(data);
    }

    public static void main(String[] args) {
        EncodingModuleInterface module = new EncodingModule();
        EncodingModuleClient client = new EncodingModuleClient(module);
        client.process("Hello DIP!");
    }
}
