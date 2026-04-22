package lovelyylayna.gwdmoderate.gWDPortalPrevention;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.*;

public class PortalPreventionConfigurationLoader<T> {
    private final File file;
    private final Class<T> clazz;
    private final Gson gson;

    private T data;

    public PortalPreventionConfigurationLoader(File dataFolder, String fileName, Class<T> clazz) {
        this.file = new File(dataFolder, fileName);
        this.clazz = clazz;
        this.gson = new GsonBuilder().setPrettyPrinting().create();

        load();
    }

    public void load() {
        try {
            if (!file.exists()) {
                file.getParentFile().mkdirs();
                file.createNewFile();
                data = clazz.getDeclaredConstructor().newInstance();
            }

            try (Reader reader = new FileReader(file)) {
                data = gson.fromJson(reader, clazz);

                if (data == null) {
                    data = clazz.getDeclaredConstructor().newInstance();
                    save();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void save() {
        try (Writer writer = new FileWriter((file))) {
            gson.toJson(data, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public T get() {
        return data;
    }

    public void set(T data) {
        this.data = data;
        save();
    }
}
