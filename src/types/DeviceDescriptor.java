package types;

import java.util.List;

public class DeviceDescriptor{
        public String type;
        public String name;
        public boolean isOn;
        public List<String> decorators;

        public DeviceDescriptor(String type, String name, boolean isOn, List<String> decorators) {
            this.type = type;
            this.name = name;
            this.isOn = isOn;
            this.decorators = decorators;
        }
}