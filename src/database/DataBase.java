package database;

import java.util.Map;
import java.util.HashMap;

public class DataBase {
    protected static final DataBase instance = new DataBase();

    private final Map<Class<?>, Map<String, Object>> map = new HashMap<>();

    public static DataBase getInstance() {
        return instance;
    }

    public Map<String, Object> getMap(Class clazz) {
        return (Map<String, Object>) map.computeIfAbsent(clazz, k -> new HashMap<>());
    }

    public void getAllRegisters() {
        map.forEach((clazz, internalMap) -> {
            System.out.println("------- Registro do tipo de classe: " + clazz.getSimpleName() + " -------");
            internalMap.values().forEach(System.out::println);
        });
    }
}
