package karol.multiplayertest.Upgrade;

import com.fasterxml.jackson.annotation.JsonIgnore;
import karol.multiplayertest.Modifiers.BulletModifier;
import karol.multiplayertest.Modifiers.PlayerModifier;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** An immutable upgrade definition. Modifier instances returned to callers are copies. */
public final class Upgrade {

    private final String name;
    private final String icon;
    private final String description;
    private final List<BulletModifier> bulletModifiers;
    private final List<PlayerModifier> playerModifiers;

    public Upgrade(String name, String icon, String description,
                   List<BulletModifier> bulletModifiers, List<PlayerModifier> playerModifiers) {
        this.name = name;
        this.icon = icon;
        this.description = description;
        this.bulletModifiers = bulletModifiers;
        this.playerModifiers = playerModifiers;
    }

    public String getName() { return name; }
    public String getIcon() { return icon; }
    public String getDescription() { return description; }

    @JsonIgnore
    public List<PlayerModifier> getPlayerModifiers() {
        return Collections.unmodifiableList(copyPlayerModifiers(playerModifiers));
    }

    public List<BulletModifier> copyBulletModifiers() {
        return Collections.unmodifiableList(copyBulletModifiers(bulletModifiers));
    }

    private static List<BulletModifier> copyBulletModifiers(List<BulletModifier> modifiers) {
        List<BulletModifier> copies = new ArrayList<>(modifiers.size());
        for (BulletModifier modifier : modifiers) copies.add(modifier.copy());
        return copies;
    }

    private static List<PlayerModifier> copyPlayerModifiers(List<PlayerModifier> modifiers) {
        List<PlayerModifier> copies = new ArrayList<>(modifiers.size());
        for (PlayerModifier modifier : modifiers) copies.add(modifier.copy());
        return copies;
    }
}
