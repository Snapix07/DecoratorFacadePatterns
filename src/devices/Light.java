package devices;

import types.IDevice;
import types.Operation;

public class Light implements IDevice {
    private boolean isOn = false;
    @Override
    public void operate(Operation operation) {
        switch (operation) {
            case ON -> on();
            case OFF -> off();
            case PARTY_MODE -> partyMode();
        }


    }

    @Override
    public Boolean isOn() {
        return isOn;
    }

    private void on(){
        System.out.println(
                isOn ?
                "Light already turned on" : "Light turned on"
        );
        isOn = true;
    }
    private void off(){

        System.out.println(
                !isOn ?
                "Light already turned off"
                : "Light turned off");
    }
    private void partyMode() {
        System.out.println(
                isOn ?
                "Light set to dim effect for party mode!"
                : "Turn on device before party mode!");
    }

    @Override
    public String toString() {

        return "Light";
    }
}
