package types;

import java.util.List;

public abstract class DeviceDecorator implements IDevice {
    protected IDevice decoratedDevice;

    public DeviceDecorator(IDevice decoratedDevice) {
        this.decoratedDevice = decoratedDevice;
    }

    @Override
    public void turnOn() {
        decoratedDevice.turnOn();
    }

    @Override
    public void turnOff() {
        decoratedDevice.turnOff();
    }

    @Override
    public void setOn(boolean on) {
        decoratedDevice.setOn(on);
    }

    @Override
    public boolean isOn() {
        return decoratedDevice.isOn();
    }

    @Override
    public String getName() {
        return decoratedDevice.getName();
    }


    @Override
    public abstract List<String> getDecorators();

    @Override
    public String toString() {
        return decoratedDevice.toString();
    }
}