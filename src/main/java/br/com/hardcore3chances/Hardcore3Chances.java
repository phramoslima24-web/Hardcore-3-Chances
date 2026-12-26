package br.com.hardcore3chances;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;

@Mod(Hardcore3Chances.MOD_ID)
public final class Hardcore3Chances {
    public static final String MOD_ID = "hardcore3chances";

    public Hardcore3Chances() {
        MinecraftForge.EVENT_BUS.register(HardcoreEvents.class);
    }
}
