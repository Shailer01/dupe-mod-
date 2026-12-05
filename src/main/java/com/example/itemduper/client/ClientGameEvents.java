package com.example.itemduper.client;

import com.example.itemduper.ItemDuper;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ClientTickEvent;

@Mod.EventBusSubscriber(modid = ItemDuper.MOD_ID, value = Dist.CLIENT)
public final class ClientGameEvents {
    private ClientGameEvents() {}

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        Minecraft minecraft = Minecraft.getInstance();
        while (ItemDuperKey.OPEN_SCREEN.get().consumeClick()) {
            if (minecraft.player != null && minecraft.screen == null) {
                minecraft.setScreen(new ItemDuperScreen());
            } else if (minecraft.screen instanceof ItemDuperScreen) {
                minecraft.setScreen(null);
            }
        }
    }
}
