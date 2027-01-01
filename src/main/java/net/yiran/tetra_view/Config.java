package net.yiran.tetra_view;

import net.neoforged.neoforge.common.ModConfigSpec;

public class Config {

    public static final ModConfigSpec SPEC;
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();
    public static final ModConfigSpec.ConfigValue<Boolean> EnableTooltip;

    static {
        EnableTooltip = BUILDER
                .define("enableTooltip", true);
        SPEC = BUILDER.build();
    }
}
