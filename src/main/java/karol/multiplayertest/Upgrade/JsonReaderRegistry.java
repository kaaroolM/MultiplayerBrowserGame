package karol.multiplayertest.Upgrade;


import karol.multiplayertest.GameHandling.bullet.BulletStatReader;
import karol.multiplayertest.Player.PlayerStatReader;
import java.util.HashMap;
import java.util.Map;

public class JsonReaderRegistry {

    //---------------------------TO BE WORKED ON LATER

    // maps the modifier Type to the modifier reader class
    private static Map<String, Class<? extends ModifierReader>> readerMap;

    static{
        readerMap = new HashMap<>();
        readerMap.put("PLAYER_STAT", PlayerStatReader.class);
        readerMap.put("BULLET_STAT", BulletStatReader.class);
    }

    public Class<? extends ModifierReader> getReader(String type){
        return readerMap.get(type);
    }
}
