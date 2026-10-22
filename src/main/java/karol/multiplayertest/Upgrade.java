package karol.multiplayertest;

import com.fasterxml.jackson.annotation.JsonIgnore;
import karol.multiplayertest.Modifiers.BulletModifier;

import java.util.ArrayList;
import java.util.List;

public class Upgrade {

    private String name;
    private String description;
    private List<BulletModifier> bulletModifiers = new ArrayList<>();
    //private List<PlayerModifier> playerStats;

    public void setName(String name){
        this.name = name;
    }

    public void setDescription(String description){
        this.description = description;
    }

    public void addBulletModifier(BulletModifier bulletModifier){
        bulletModifiers.add(bulletModifier);
    }

    public String getName(){
        return name;
    }
    public String getDescription(){
        return description;
    }

    @JsonIgnore
    public List<BulletModifier> getBulletModifiers(){
        return bulletModifiers;
    }

    public List<BulletModifier> copyBulletModifiers(){
        List<BulletModifier> modifiers = new ArrayList<>();
        for (BulletModifier bulletModifier : bulletModifiers){
            modifiers.add(bulletModifier.copy());
        }
        return modifiers;
    }

}
