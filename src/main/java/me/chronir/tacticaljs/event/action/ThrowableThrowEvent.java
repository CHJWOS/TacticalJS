package me.chronir.tacticaljs.event.action;

import me.xjqsh.lrtactical.item.index.ThrowableIndex;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class ThrowableThrowEvent extends AbstractEquipmentInteractEvent {

    private final Level world;

    private final ThrowableIndex<?, ?> index;

    public ThrowableThrowEvent(Level world, LivingEntity entity, ItemStack item, ThrowableIndex<?, ?> index) {
        super(entity, item);
        this.world = world;
        this.index = index;
    }


    public Level getWorld() {
        return world;
    }

    public ThrowableIndex<?, ?> getIndex() {
        return index;
    }
}
