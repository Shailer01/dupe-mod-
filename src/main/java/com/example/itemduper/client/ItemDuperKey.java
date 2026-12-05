package com.example.itemduper.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.neoforged.neoforge.common.util.Lazy;
import org.lwjgl.glfw.GLFW;

public final class ItemDuperKey {
    private ItemDuperKey() {}

    public static final Lazy<KeyMapping> OPEN_SCREEN = Lazy.of(() -> new KeyMapping(
            "key.itemduper.open",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_F6,
            "key.categories.itemduper"
    ));
}
