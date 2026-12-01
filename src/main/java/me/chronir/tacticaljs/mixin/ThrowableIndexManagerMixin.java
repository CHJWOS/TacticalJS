package me.chronir.tacticaljs.mixin;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import dev.latvian.mods.kubejs.script.ScriptType;
import me.chronir.tacticaljs.event.TacticalJSEvents;
import me.chronir.tacticaljs.event.index.ThrowableIndexLoadEvent;
import me.xjqsh.lrtactical.resource.manager.ThrowableIndexManager;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.profiling.ProfilerFiller;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Map;

@Mixin(ThrowableIndexManager.class)
public abstract class ThrowableIndexManagerMixin {

    @Inject(method = "apply(Ljava/util/Map;Lnet/minecraft/server/packs/resources/ResourceManager;Lnet/minecraft/util/profiling/ProfilerFiller;)V", at = @At("HEAD"), remap = false)
    private void tacticaljs$onApply(Map<ResourceLocation, JsonElement> map, ResourceManager pResourceManager, ProfilerFiller pProfiler, CallbackInfo ci) {
        if (!TacticalJSEvents.THROWABLE_INDEX_LOAD.hasListeners()) {
            return;
        }

        map.forEach((id, json) -> {
            ThrowableIndexLoadEvent event = new ThrowableIndexLoadEvent(id, json);
            TacticalJSEvents.THROWABLE_INDEX_LOAD.post(ScriptType.STARTUP, event);
            TacticalJSEvents.THROWABLE_INDEX_LOAD.post(ScriptType.SERVER, event);

            if (event.isRemove()) {
                map.remove(id);
            } else if (event.isModified()) {
                map.put(id, JsonParser.parseString(event.getJson()));
            }
        });
    }
}
