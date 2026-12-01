package me.chronir.tacticaljs;

import dev.latvian.mods.kubejs.KubeJSPlugin;
import me.chronir.tacticaljs.event.TacticalJSEvents;

public class TacticalJSPlugin extends KubeJSPlugin {
    @Override
    public void registerEvents() {
        TacticalJSEvents.GROUP.register();
    }
}
