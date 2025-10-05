package devices;

import types.Device;
import types.Operation;

public class MusicSystem implements Device {

    @Override
    public void operate(Operation operation) {
        switch (operation) {
            case ON -> play();
            case OFF -> off();
            case PARTY_MODE -> partyMode();
        }
    }

    private void play(){
        System.out.println("Music playing");
    }
    private void off(){
        System.out.println("Music turned off");
    }
    private void partyMode() {
        System.out.println("Music volume set to high for party mode!");
    }

    @Override
    public String toString() {
        return "MusicSystem";
    }
}
