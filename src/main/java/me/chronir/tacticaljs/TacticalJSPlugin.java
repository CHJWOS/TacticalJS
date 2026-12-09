package me.chronir.tacticaljs;

import dev.latvian.mods.kubejs.KubeJSPlugin;
import me.chronir.tacticaljs.event.TJSClientEvents;
import me.chronir.tacticaljs.event.TJSServerEvents;

public class TacticalJSPlugin extends KubeJSPlugin {
    @Override
    public void registerEvents() {
        TJSServerEvents.GROUP.register();
        TJSClientEvents.GROUP.register();
    }
}
