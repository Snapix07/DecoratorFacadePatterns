import cli.HomeAutomationCLI;
import data.StorageManager;
import types.DeviceDescriptor;
import factory.DeviceFactory;
import types.IDevice;
import decorators.EnergySaving;
import decorators.RemoteAccess;
import decorators.VoiceControl;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException, URISyntaxException {
        DeviceFactory deviceFactory = new DeviceFactory();
        StorageManager storageManager = new StorageManager();

        List<DeviceDescriptor> descriptors = storageManager.load();
        List<IDevice> devices = new ArrayList<>();

        for (DeviceDescriptor desc : descriptors) {
            IDevice device = deviceFactory.createDevice(desc.type, desc.name);
            device.setOn(desc.isOn);


            if (desc.decorators != null) {
                for (String dec : desc.decorators) {
                    switch (dec) {
                        case "EnergySaving" -> device = new EnergySaving(device);
                        case "VoiceControl" -> device = new VoiceControl(device);
                        case "RemoteAccess" -> device = new RemoteAccess(device);
                        default -> System.out.println(
                                "Unknown decorator '" + dec + "' for device " + device.getName());
                    }
                }
            }
            devices.add(device);
        }


        HomeAutomationCLI cli = new HomeAutomationCLI(devices, storageManager, deviceFactory);
        cli.run();
    }
}
