package karol.multiplayertest;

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

    public List<BulletModifier> getBulletModifiers(){
        return bulletModifiers;
    }

}
