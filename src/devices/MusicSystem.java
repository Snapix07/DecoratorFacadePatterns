package devices;

import types.IDevice;
import java.util.ArrayList;
import java.util.List;

public class MusicSystem implements IDevice {
    private final String name;
    private boolean isOn = false;

    public MusicSystem(String name) {
        this.name = name;
    }

    @Override
    public void turnOn() {
        if (!isOn) {
            System.out.println(name + " is now ON");
            this.isOn = true;
        }
    }
    public void showVolume(){
        System.out.println();
    }

    @Override
    public void turnOff() {
        if (isOn) {
            System.out.println(name + " is now OFF");
            this.isOn = false;
        }
    }

    @Override
    public void setOn(boolean on) {
        this.isOn = on;
        System.out.println(name + " state set to " + (on ? "ON" : "OFF"));
    }

    @Override
    public String getBaseType() {
        return "MusicSystem";
    }

    @Override
    public boolean isOn() {
        return isOn;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public List<String> getDecorators() {
        return new ArrayList<>();
    }

    @Override
    public String toString() {
        return name + " (MusicSystem)";
    }

}