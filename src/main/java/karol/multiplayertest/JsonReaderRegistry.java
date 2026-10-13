package karol.multiplayertest;

import java.util.HashMap;
import java.util.Map;

public class JsonReaderRegistry {
    // maps the modifier Type to the modifier reader instance
    private static Map<String, ModifierReader> readerMap;

    static{
        readerMap = new HashMap<>();
    }

    public static ModifierReader getReader(String type){
        return readerMap.get(type);
    }
}
