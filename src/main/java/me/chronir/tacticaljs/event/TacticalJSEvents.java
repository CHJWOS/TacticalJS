package me.chronir.tacticaljs.event;

import dev.latvian.mods.kubejs.event.EventGroup;
import dev.latvian.mods.kubejs.event.EventHandler;
import dev.latvian.mods.kubejs.script.ScriptTypePredicate;

public interface TacticalJSEvents {
    EventGroup GROUP = EventGroup.of("TacticalJSEvents");

    EventHandler THROWABLE_INDEX_LOAD = GROUP.add("throwableIndexLoad", ScriptTypePredicate.STARTUP_OR_SERVER, () -> ThrowableIndexLoadEvent.class);
}
