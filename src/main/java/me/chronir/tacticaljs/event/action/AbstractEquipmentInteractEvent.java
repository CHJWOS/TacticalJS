package me.chronir.tacticaljs.event.action;

import dev.latvian.mods.kubejs.entity.LivingEntityEventJS;
import me.xjqsh.lrtactical.api.item.ICustomItem;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public abstract class AbstractEquipmentInteractEvent extends LivingEntityEventJS {

    private final LivingEntity entity;

    private final ItemStack equipment;

    public AbstractEquipmentInteractEvent(LivingEntity entity, ItemStack item) {
        this.entity = entity;
        this.equipment = item;
    }

    public ItemStack getEquipment() {
        return equipment;
    }

    public ResourceLocation getEquipmentId() {
        Item item = this.equipment.getItem();
        if(item instanceof ICustomItem customItem) {
            return customItem.getId(equipment);
        }
        return null;
    }

    @Override
    public LivingEntity getEntity() {
        return entity;
    }
}
