package factory;

import devices.Light;
import devices.MusicSystem;
import devices.SecurityCamera;
import devices.Thermostat;
import types.IDevice;

public class DeviceFactory {
    public IDevice createDevice(String type,String name) {
        return switch (type){
            case "Light" -> new Light(name);
            case "MusicSystem" -> new MusicSystem(name);
            case "Thermostat" -> new Thermostat(name);
            case "SecurityCamera" -> new SecurityCamera(name);
            default -> throw new Error("Unknown device type: " + type);
        };
    }
}
