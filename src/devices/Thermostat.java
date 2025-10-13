package devices;

import types.IDevice;
import types.Operation;

public class Thermostat implements IDevice {

    @Override
    public void operate(Operation operation) {
        switch (operation) {
            case HEAT -> heat();
            case COOL -> cool();
        }

    }

    @Override
    public Boolean isOn() {
        return null;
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
