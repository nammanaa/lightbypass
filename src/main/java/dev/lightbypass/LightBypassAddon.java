package dev.lightbypass;

import meteordevelopment.meteorclient.addons.MeteorAddon;
import meteordevelopment.meteorclient.systems.modules.Modules;

public class LightBypassAddon extends MeteorAddon {
    @Override
    public void onInitialize() {
        Modules.get().add(new LightBypass());
    }

    @Override
    public String getPackage() {
        return "dev.lightbypass";
    }
}
