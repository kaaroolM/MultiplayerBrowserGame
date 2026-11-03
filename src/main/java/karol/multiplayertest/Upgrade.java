package karol.multiplayertest;

import com.fasterxml.jackson.annotation.JsonIgnore;
import karol.multiplayertest.Modifiers.BulletModifier;
import karol.multiplayertest.Modifiers.PlayerModifier;

import java.util.ArrayList;
import java.util.List;

public class Upgrade {

    private String name;
    private String icon;
    private String description;

    private List<BulletModifier> bulletModifiers = new ArrayList<>();
    private List<PlayerModifier> playerModifiers = new ArrayList<>();

    public void setName(String name){
        this.name = name;
    }

    public void setDescription(String description){
        this.description = description;
    }

    public void setIcon(String icon){
        this.icon = icon;
    }

    public void addBulletModifier(BulletModifier bulletModifier){
        bulletModifiers.add(bulletModifier);
    }

    public void addPlayerModifier(PlayerModifier playerModifier){ playerModifiers.add(playerModifier); }

    public String getName(){
        return name;
    }
    public String getIcon(){
        return icon;
    }
    public String getDescription(){
        return description;
    }

    @JsonIgnore
    public List<BulletModifier> getBulletModifiers(){
        return bulletModifiers;
    }

    @JsonIgnore
    public List<PlayerModifier> getPlayerModifiers(){ return playerModifiers; }

    public List<BulletModifier> copyBulletModifiers(){
        List<BulletModifier> modifiers = new ArrayList<>();
        for (BulletModifier bulletModifier : bulletModifiers){
            modifiers.add(bulletModifier.copy());
        }
        return modifiers;
    }

}
