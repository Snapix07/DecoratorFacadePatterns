package cli;

import builder.DeviceBuilder;
import factory.DeviceFactory;
import data.StorageManager;
import types.IDevice;

import java.awt.*;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class HomeAutomationCLI {
    private final List<IDevice> devices;
    private final StorageManager storage;
    private final DeviceFactory factory;
    private final Scanner scanner;

    public HomeAutomationCLI(List<IDevice> devices, StorageManager storage, DeviceFactory factory) {
        this.devices = devices;
        this.storage = storage;
        this.factory = factory;
        this.scanner = new Scanner(System.in);
    }

    public void run() throws IOException, URISyntaxException {
        while (true) {
            printMenu();
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1 -> viewDevices();
                case 2 -> addDevice();
                case 3 -> toggleDeviceState();
                case 4 -> removeDecorator();
                case 5 -> addDecorator();
                case 6 -> partyMode();
                case 7 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n--- Smart Home CLI ---");
        System.out.println("1. View all devices");
        System.out.println("2. Add a new device");
        System.out.println("3. Turn a device ON/OFF");
        System.out.println("4. Remove decorator from device");
        System.out.println("5. Add decorator to device");
        System.out.println("6. Party mode");
        System.out.println("7. Exit");
        System.out.print("Enter your choice: ");
    }

    private void viewDevices() {
        System.out.println("\n--- Your Devices ---");
        if (devices.isEmpty()) {
            System.out.println("No devices configured.");
            return;
        }
        for (int i = 0; i < devices.size(); i++) {
            IDevice device = devices.get(i);
            System.out.printf("%d. %s - Status: %s\n",
                    i + 1,
                    device.toString(),
                    device.isOn() ? "ON" : "OFF");
        }
    }

    private void addDevice() {
        try {
            System.out.print("Enter device type (Light, MusicSystem, Thermostat, SecurityCamera): ");
            String type = scanner.nextLine();
            System.out.print("Enter device name: ");
            String name = scanner.nextLine();

            IDevice baseDevice = factory.createDevice(type, name);
            DeviceBuilder builder = new DeviceBuilder(baseDevice);

            System.out.print("Add VoiceControl? (y/n): ");
            if (scanner.nextLine().equalsIgnoreCase("y")) {
                builder.withVoiceControl();
            }
            System.out.print("Add EnergySaving? (y/n): ");
            if (scanner.nextLine().equalsIgnoreCase("y")) {
                builder.withEnergySaving();
            }
            System.out.print("Add RemoteAccess? (y/n): ");
            if (scanner.nextLine().equalsIgnoreCase("y")) {
                builder.withRemoteAccess();
            }

            IDevice newDevice = builder.build();
            devices.add(newDevice);
            storage.save(devices);
            System.out.println("Device '" + name + "' added successfully!");

        } catch (IllegalArgumentException e) {
            System.err.println("Error adding device: " + e.getMessage());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void toggleDeviceState() throws IOException {
        viewDevices();
        if (devices.isEmpty()) return;

        System.out.print("Enter the number of the device to toggle: ");
        int deviceNum = Integer.parseInt(scanner.nextLine());

        if (deviceNum > 0 && deviceNum <= devices.size()) {
            IDevice device = devices.get(deviceNum - 1);

            if (device.isOn()) {
                device.turnOff();
            } else {
                device.turnOn();
            }
            storage.save(devices);
            System.out.println("Device '" + device.getName() + "' state updated.");
        } else {
            System.out.println("Invalid device number.");
        }
    }
    private void removeDecorator() throws IOException {
        viewDevices();
        if (devices.isEmpty()) return;

        System.out.print("Enter the number of the device to remove decorator: ");
        int deviceNum = Integer.parseInt(scanner.nextLine());
        IDevice device = devices.get(deviceNum - 1);

        System.out.print("Enter the name of the decorator: ");
        String decoratorName = scanner.nextLine();


        List<String> decs = new ArrayList<>(device.getDecorators());
        if (decs.remove(decoratorName)) {
            System.out.println("Removed decorator: " + decoratorName);
        } else {
            System.out.println("No such decorator found.");
        }


        IDevice newDevice = factory.createDevice(device.getBaseType(), device.getName());
//        newDevice.setOn(device.isOn());
        for (String d : decs) {
            switch (d) {
                case "VoiceControl" -> newDevice = new decorators.VoiceControl(newDevice);
                case "EnergySaving" -> newDevice = new decorators.EnergySaving(newDevice);
                case "RemoteAccess" -> newDevice = new decorators.RemoteAccess(newDevice);
            }
        }

        devices.set(deviceNum - 1, newDevice);
        storage.save(devices);
        System.out.println("Device updated and saved!");
    }
    private void addDecorator() throws IOException {
        viewDevices();
        if (devices.isEmpty()) return;
        System.out.print("Enter the number of the device to add decorator: ");
        int deviceNum = Integer.parseInt(scanner.nextLine());
        IDevice device = devices.get(deviceNum - 1);
        System.out.print("Enter the name of the decorator: ");
        String decoratorName = scanner.nextLine();
        List<String> decs = new java.util.ArrayList<>(device.getDecorators());
        if(!decs.contains(decoratorName)){
            decs.add(decoratorName);
        }
        System.out.println("Added decorator: " + decoratorName);
        IDevice newDevice = factory.createDevice(device.getBaseType(), device.getName());
        newDevice.setOn(device.isOn());
        for (String d : decs) {
            switch (d) {
                case "VoiceControl" -> newDevice = new decorators.VoiceControl(newDevice);
                case "EnergySaving" -> newDevice = new decorators.EnergySaving(newDevice);
                case "RemoteAccess" -> newDevice = new decorators.RemoteAccess(newDevice);

            }

        }
        devices.set(deviceNum - 1, newDevice);
        storage.save(devices);
        System.out.println("Added decorator: " + decoratorName + " and saved changes!");

    }
    private void partyMode() throws URISyntaxException, IOException {
        Desktop desktop = Desktop.getDesktop();
        desktop.browse(new URI("https://youtu.be/dQw4w9WgXcQ?si=LmUMvL_5p0rLfipZ"));
    }
}