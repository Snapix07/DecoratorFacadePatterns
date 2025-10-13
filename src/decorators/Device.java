package decorators;

import types.IDevice;
import types.Operation;

public class Device implements IDevice {
    protected IDevice device;
    public Device(IDevice device) {
        this.device = device;
    }
    @Override
    public void operate(Operation operation) {
        device.operate(operation);
    }

    @Override
    public Boolean isOn() {
        return device.isOn();
    }

    @Override
    public String toString() {
        return device.toString();
    }
}
