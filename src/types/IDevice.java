package types;

import java.util.List;

public interface IDevice {
    void turnOn();
    void turnOff();
    boolean isOn();
    String getName();
    List<String> getDecorators();
    void setOn(boolean on);
    String getBaseType();
}