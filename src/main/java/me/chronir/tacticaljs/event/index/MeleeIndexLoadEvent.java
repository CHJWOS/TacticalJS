package me.chronir.tacticaljs.event.index;

import com.google.gson.JsonElement;
import dev.aika.taczjs.forge.events.AbstractIndexLoadEvent;
import net.minecraft.resources.ResourceLocation;

public class MeleeIndexLoadEvent extends AbstractIndexLoadEvent {
    public MeleeIndexLoadEvent(ResourceLocation id, JsonElement json) {
        super(id, json);
    }

    public void removeMelee() {
        setRemove(true);
    }
}
