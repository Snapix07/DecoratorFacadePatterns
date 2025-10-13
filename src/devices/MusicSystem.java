package devices;

import types.IDevice;
import types.Operation;

public class MusicSystem implements IDevice {
    private boolean isOn = false;
    @Override
    public void operate(Operation operation) {
        switch (operation) {
            case ON -> play();
            case OFF -> off();
            case PARTY_MODE -> partyMode();
        }
    }

    @Override
    public Boolean isOn() {
        return isOn;
    }

    private void play(){
        System.out.println(isOn ?  "Music is already playing": "Music is playing");
        isOn = true;
    }
    private void off(){
        System.out.println(!isOn ? "Music is already turned off":"Music turned off");
        isOn = false;
    }
    private void partyMode() {
        System.out.println( isOn?"Music volume set to high for party mode!": "Turn on device before party mode!");
    }

    @Override
    public String toString() {
        return "MusicSystem";
    }
}
