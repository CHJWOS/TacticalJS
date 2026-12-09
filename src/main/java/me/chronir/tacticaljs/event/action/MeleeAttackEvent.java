package me.chronir.tacticaljs.event.action;

import dev.latvian.mods.kubejs.event.EventExit;
import me.xjqsh.lrtactical.api.melee.MeleeAction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import java.util.List;

public class MeleeAttackEvent extends AbstractEquipmentInteractEvent {

    private final MeleeAction action;

    private final List<Entity> rawTargets;

    private final int combo;

    public MeleeAttackEvent(Player player, ItemStack item, MeleeAction action, List<Entity> targets, int combo) {
        super(player, item);
        this.action = action;
        this.rawTargets = targets;
        this.combo = combo;
    }

    public void cancelAttack() throws EventExit {
        this.cancel();
    }

    public MeleeAction getAction() {
        return action;
    }

    public List<Entity> getRawTargets() {
        return rawTargets;
    }

    public int getCombo() {
        return combo;
    }
}
