package me.chronir.tacticaljs.event.index;

import com.google.gson.JsonElement;
import dev.aika.taczjs.forge.events.AbstractIndexLoadEvent;
import net.minecraft.resources.ResourceLocation;

public class ThrowableIndexLoadEvent extends AbstractIndexLoadEvent {
    public ThrowableIndexLoadEvent(ResourceLocation id, JsonElement json) {
        super(id, json);
    }

    public void removeThrowable() {
        setRemove(true);
    }
}
