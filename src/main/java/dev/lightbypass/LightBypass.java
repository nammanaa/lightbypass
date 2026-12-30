package dev.lightbypass;

import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Categories;
import meteordevelopment.meteorclient.systems.modules.Module;

public class LightBypass extends Module {
    private final SettingGroup sgGeneral = settings.getDefaultGroup();

    private final Setting<Integer> belowY = sgGeneral.add(new IntSetting.Builder()
        .name("below-y")
        .description("Light everything lower than this height.")
        .defaultValue(-1)
        .range(-64, 320)
        .sliderRange(-64, 64)
        .onChanged(value -> refresh())
        .build()
    );

    private final Setting<Integer> lightLevel = sgGeneral.add(new IntSetting.Builder()
        .name("light-level")
        .description("Minimum light level applied in that area.")
        .defaultValue(15)
        .range(1, 15)
        .sliderRange(1, 15)
        .onChanged(value -> refresh())
        .build()
    );

    public LightBypass() {
        super(Categories.Render, "light-bypass", "Makes areas below a chosen height visible.");
    }

    @Override
    public void onActivate() {
        LightState.enable(belowY.get(), lightLevel.get());
        reloadChunks();
    }

    @Override
    public void onDeactivate() {
        LightState.disable();
        reloadChunks();
    }

    private void refresh() {
        if (!isActive()) return;
        LightState.enable(belowY.get(), lightLevel.get());
        reloadChunks();
    }

    private void reloadChunks() {
        if (mc.world != null && mc.worldRenderer != null) mc.worldRenderer.reload();
    }
}
