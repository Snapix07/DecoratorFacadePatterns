package devices;

import types.Device;
import types.Operation;

public class Thermostat implements Device {

    @Override
    public void operate(Operation operation) {
        switch (operation) {
            case HEAT -> heat();
            case COOL -> cool();
        }

    }
    private void heat(){
        System.out.println("Thermostat increases the temperature");
    }
    private void cool(){
        System.out.println("Thermostat decreases the temperature");
    }

    @Override
    public String toString() {
        return "Thermostat";
    }
}
