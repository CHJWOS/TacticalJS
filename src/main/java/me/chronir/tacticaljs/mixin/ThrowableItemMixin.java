package me.chronir.tacticaljs.mixin;

import dev.latvian.mods.kubejs.event.EventResult;
import me.chronir.tacticaljs.event.TJSServerEvents;
import me.chronir.tacticaljs.event.action.ThrowableThrowEvent;
import me.xjqsh.lrtactical.item.ThrowableItem;
import me.xjqsh.lrtactical.item.index.ThrowableIndex;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ThrowableItem.class, remap = false)
public abstract class ThrowableItemMixin {

    @Inject(method = "onThrow", at = @At("HEAD"), cancellable = true)
    private void onThrow(Level world, LivingEntity entity, ItemStack stack, ThrowableIndex<?, ?> index, CallbackInfo ci) {

        if(!TJSServerEvents.THROWABLE_THROW.hasListeners()) return;

        var throwableThrowEvent = new ThrowableThrowEvent(world, entity, stack, index);

        EventResult result = TJSServerEvents.THROWABLE_THROW.post(throwableThrowEvent);
        if(result.interruptFalse()) ci.cancel();

    }

}
