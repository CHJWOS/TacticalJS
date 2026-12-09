package me.chronir.tacticaljs.event;

import dev.latvian.mods.kubejs.event.EventGroup;
import dev.latvian.mods.kubejs.event.EventHandler;
import dev.latvian.mods.kubejs.script.ScriptTypePredicate;
import me.chronir.tacticaljs.event.action.MeleeAttackEvent;
import me.chronir.tacticaljs.event.action.ThrowableThrowEvent;
import me.chronir.tacticaljs.event.index.ConsumableIndexLoadEvent;
import me.chronir.tacticaljs.event.index.MeleeIndexLoadEvent;
import me.chronir.tacticaljs.event.index.ThrowableIndexLoadEvent;

public interface TJSServerEvents {

    EventGroup GROUP = EventGroup.of("TJSServerEvents");

    EventHandler THROWABLE_INDEX_LOAD = GROUP.add("throwableIndexLoad", ScriptTypePredicate.STARTUP_OR_SERVER, () -> ThrowableIndexLoadEvent.class);
    EventHandler MELEE_INDEX_LOAD = GROUP.add("meleeIndexLoad", ScriptTypePredicate.STARTUP_OR_SERVER, () -> MeleeIndexLoadEvent.class);
    EventHandler CONSUMABLE_INDEX_LOAD = GROUP.add("consumableIndexLoad", ScriptTypePredicate.STARTUP_OR_SERVER, () -> ConsumableIndexLoadEvent.class);

    EventHandler MELEE_ATTACK = GROUP.server("meleeAttack", () -> MeleeAttackEvent.class);
    EventHandler THROWABLE_THROW = GROUP.server("throwableThrow", () -> ThrowableThrowEvent.class);

}
