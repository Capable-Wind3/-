package practice8.storage;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.DeserializationFeature;
import practice8.model.EnergyResult;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class JsonStorage {

    private final ObjectMapper objectMapper = new ObjectMapper()
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    private final File file = new File("data/energy-results.json");

    public List<EnergyResult> load() {
        try {
            if (!file.exists()) {
                return new ArrayList<>();
            }
            return objectMapper.readValue(
                    file,
                    new TypeReference<List<EnergyResult>>() {}
            );
        } catch (IOException e) {
            System.out.println("Ошибка загрузки истории: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public void save(List<EnergyResult> results) {
        try {
            file.getParentFile().mkdirs();
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(file, results);
        } catch (IOException e) {
            System.out.println("Ошибка сохранения истории: " + e.getMessage());
        }
    }
}
