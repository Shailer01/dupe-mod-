package com.example.itemduper.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;

/**
 * Client-side inventory viewer and safe local simulator.
 * The simulate action intentionally does not change ItemStacks or send packets.
 */
public final class ItemDuperScreen extends Screen {
    private final List<Integer> occupiedSlots = new ArrayList<>();
    private int selectedIndex = 0;
    private int requestedAmount = 1;
    private String status = "Selecciona un objeto de tu inventario.";

    public ItemDuperScreen() {
        super(Component.literal("Item Duper Client"));
    }

    @Override
    protected void init() {
        rebuildOccupiedSlots();
        int center = this.width / 2;
        int top = this.height / 2 - 70;

        addRenderableWidget(Button.builder(Component.literal("< Anterior"), button -> {
            if (!occupiedSlots.isEmpty()) selectedIndex = Math.floorMod(selectedIndex - 1, occupiedSlots.size());
            status = "Objeto seleccionado actualizado.";
        }).bounds(center - 150, top + 42, 90, 20).build());

        addRenderableWidget(Button.builder(Component.literal("Siguiente >"), button -> {
            if (!occupiedSlots.isEmpty()) selectedIndex = (selectedIndex + 1) % occupiedSlots.size();
            status = "Objeto seleccionado actualizado.";
        }).bounds(center + 60, top + 42, 90, 20).build());

        addRenderableWidget(Button.builder(Component.literal("-"), button -> {
            requestedAmount = Math.max(1, requestedAmount - 1);
        }).bounds(center - 65, top + 75, 30, 20).build());

        addRenderableWidget(Button.builder(Component.literal("+"), button -> {
            requestedAmount = Math.min(64, requestedAmount + 1);
        }).bounds(center + 35, top + 75, 30, 20).build());

        addRenderableWidget(Button.builder(Component.literal("Simular intento"), button -> {
            ItemStack stack = getSelectedStack();
            if (stack.isEmpty()) {
                status = "No hay ningún objeto seleccionado.";
            } else {
                status = "Simulación local registrada: " + requestedAmount + " x "
                        + stack.getHoverName().getString() + ". Inventario sin modificar.";
            }
        }).bounds(center - 75, top + 108, 150, 20).build());

        addRenderableWidget(Button.builder(Component.literal("Cerrar"), button -> onClose())
                .bounds(center - 40, top + 140, 80, 20).build());
    }

    private void rebuildOccupiedSlots() {
        occupiedSlots.clear();
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null) return;
        Inventory inventory = minecraft.player.getInventory();
        for (int slot = 0; slot < inventory.items.size(); slot++) {
            if (!inventory.items.get(slot).isEmpty()) occupiedSlots.add(slot);
        }
        if (selectedIndex >= occupiedSlots.size()) selectedIndex = 0;
    }

    private ItemStack getSelectedStack() {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null || occupiedSlots.isEmpty()) return ItemStack.EMPTY;
        int slot = occupiedSlots.get(Math.floorMod(selectedIndex, occupiedSlots.size()));
        return minecraft.player.getInventory().items.get(slot);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        renderBackground(graphics, mouseX, mouseY, partialTick);
        int center = this.width / 2;
        int top = this.height / 2 - 70;
        graphics.drawCenteredString(this.font, this.title, center, top, 0xFFFFFF);

        ItemStack selected = getSelectedStack();
        String itemText = selected.isEmpty()
                ? "Inventario vacío"
                : selected.getHoverName().getString() + "  |  En pila: " + selected.getCount();
        graphics.drawCenteredString(this.font, itemText, center, top + 22, 0xE0E0E0);
        graphics.drawCenteredString(this.font, "Cantidad para simular: " + requestedAmount,
                center, top + 80, 0xFFFFFF);
        graphics.drawCenteredString(this.font, status, center, top + 174, 0xFFCC66);
        graphics.drawCenteredString(this.font, "Modo cliente: no modifica el servidor ni tu inventario.",
                center, top + 190, 0xAAAAAA);
        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
