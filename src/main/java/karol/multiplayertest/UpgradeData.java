package karol.multiplayertest;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class UpgradeData {

    private String name;
    private String description;
    private List<UpgradeModifierData> modifiers = new ArrayList<>();

    public UpgradeData() {
    }

    public UpgradeData(String name, String description, List<UpgradeModifierData> modifiers) {
        this.name = name;
        this.description = description;
        this.modifiers = new ArrayList<>(modifiers);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<UpgradeModifierData> getModifiers() {
        return Collections.unmodifiableList(modifiers);
    }

    public void setModifiers(List<UpgradeModifierData> modifiers) {
        this.modifiers = new ArrayList<>(modifiers);
    }

    public List<UpgradeModifierData> getModifiersByType(String type) {
        List<UpgradeModifierData> matchingModifiers = new ArrayList<>();
        for (UpgradeModifierData modifier : modifiers) {
            if (type.equals(modifier.getType())) {
                matchingModifiers.add(modifier);
            }
        }

        return matchingModifiers;
    }
}
