package me.chronir.tacticaljs.mixin;

import dev.latvian.mods.kubejs.event.EventResult;
import me.chronir.tacticaljs.event.TJSServerEvents;
import me.chronir.tacticaljs.event.action.MeleeAttackEvent;
import me.xjqsh.lrtactical.api.melee.MeleeAction;
import me.xjqsh.lrtactical.item.MeleeItem;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(value = MeleeItem.class, remap = false)
public abstract class MeleeItemMixin {

    @Inject(method = "attack", at = @At("HEAD"), cancellable = true)
    public void attack(Player attacker, ItemStack stack, MeleeAction action, List<Entity> targets, int combo, CallbackInfo ci) {
        if(!TJSServerEvents.MELEE_ATTACK.hasListeners()) return;

        var meleeAttackEvent = new MeleeAttackEvent(attacker, stack, action, targets, combo);

        EventResult result = TJSServerEvents.MELEE_ATTACK.post(meleeAttackEvent);
        if(result.interruptFalse()) ci.cancel();
    }

}
