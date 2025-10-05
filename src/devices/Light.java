package devices;

import types.Device;
import types.Operation;

public class Light implements Device {

    @Override
    public void operate(Operation operation) {
        switch (operation) {
            case ON -> on();
            case OFF -> off();
            case PARTY_MODE -> partyMode();
        }


    }
    private void on(){
        System.out.println("Light turned on");
    }
    private void off(){
        System.out.println("Light turned off");
    }
    private void partyMode() {
        System.out.println("Light set to dim effect for party mode!");
    }

    @Override
    public String toString() {

        return "Light";
    }
}
