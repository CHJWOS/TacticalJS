package me.chronir.tacticaljs.mixin;

import com.google.gson.JsonElement;
import me.chronir.tacticaljs.event.TacticalJSEvents;
import me.chronir.tacticaljs.event.ThrowableIndexLoadEvent;
import me.xjqsh.lrtactical.resource.manager.ThrowableIndexManager;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.profiling.ProfilerFiller;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.Map;

@Mixin(ThrowableIndexManager.class)
public abstract class ThrowableIndexManagerMixin {
    @Inject(method = "apply(Ljava/util/Map;Lnet/minecraft/server/packs/resources/ResourceManager;Lnet/minecraft/util/profiling/ProfilerFiller;)V", at = @At("HEAD"), remap = false)
    private void tacticaljs$onApply(Map<ResourceLocation, JsonElement> map, ResourceManager pResourceManager, ProfilerFiller pProfiler, CallbackInfo ci) {
        if (!TacticalJSEvents.THROWABLE_INDEX_LOAD.hasListeners()) {
            return;
        }

        for (Map.Entry<ResourceLocation, JsonElement> entry : new ArrayList<>(map.entrySet())) {
            ThrowableIndexLoadEvent event = new ThrowableIndexLoadEvent(entry.getKey(), entry.getValue());
            TacticalJSEvents.THROWABLE_INDEX_LOAD.post(event);

            if (event.isRemoved()) {
                map.remove(entry.getKey());
            } else if (event.getReplacement() != null) {
                map.put(entry.getKey(), event.getReplacement());
            }
        }
    }
}
