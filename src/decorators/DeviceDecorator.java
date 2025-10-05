package decorators;

import types.Device;
import types.Operation;

public class DeviceDecorator implements Device {
    protected Device device;
    public DeviceDecorator(Device device) {
        this.device = device;
    }
    @Override
    public void operate(Operation operation) {
        device.operate(operation);
    }
    @Override
    public String toString() {
        return device.toString();
    }
}
