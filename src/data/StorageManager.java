package data;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import types.DeviceDescriptor;
import types.IDevice;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class StorageManager {
    private final String filePath = "data.json";
    private final Gson gson = new Gson();

    public void save(List<IDevice> devices) throws IOException {
        List<DeviceDescriptor> descriptors = new ArrayList<>();

        for (IDevice d : devices) {
            descriptors.add(new DeviceDescriptor(
                    d.getBaseType(),
                    d.getName(),
                    d.isOn(),
                    d.getDecorators()
            ));
        }

        try (FileWriter writer = new FileWriter(filePath)) {
            gson.toJson(descriptors, writer);
        }
    }

    public List<DeviceDescriptor> load(){
        try(FileReader fileReader = new FileReader(filePath)) {
            Type type = new TypeToken<List<DeviceDescriptor>>() {}.getType();
            List<DeviceDescriptor> devices = gson.fromJson(fileReader, type);

            if(devices == null) return new ArrayList<>();
            return devices;
        } catch (IOException e) {
            return new ArrayList<>();
        }
    }

}
