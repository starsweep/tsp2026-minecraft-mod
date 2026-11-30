package com.example.examplemod.client;

import com.example.examplemod.data.ModAttachments;
import com.example.examplemod.skilltree.SkillRegistry;
import com.example.examplemod.skilltree.SkillRules;
import com.example.examplemod.skilltree.records.SkillNode;
import com.example.examplemod.skilltree.records.UnlockSkillPayload;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ItemStack;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import org.jspecify.annotations.NonNull;

import java.util.Set;
import java.util.ArrayList;
import java.util.List;

import static com.example.examplemod.client.ModKeyMappings.OPEN_MENU;

@EventBusSubscriber
public class SkillMenu extends Screen {
    private static final int NODE_SIZE = 24;
    private static final int MARGIN = 20;

    private static final int COST_OK = 0xFF9BCF7F; // soft green
    private static final int COST_NO = 0xFFD98880; // soft red

    private double offsetX = 0, offsetY = 0, scale = 1;

    // pull unlocked data from attachment
    private Set<String> unlocked() {
        assert Minecraft.getInstance().player != null;
        return Minecraft.getInstance().player.getData(ModAttachments.SKILLS).unlocked();
    }

    public SkillMenu() {
        super(Component.literal("Skill Tree"));
    }

    // Map window bounds
    private int left()   { return MARGIN; }
    private int top()    { return MARGIN; }
    private int right()  { return width - MARGIN; }
    private int bottom() { return height - MARGIN; }

    private double centerX() { return (left() + right()) / 2.0; }
    private double centerY() { return (top() + bottom()) / 2.0; }

    private int nodeSize() { return Math.max(4, (int) Math.round(NODE_SIZE * scale)); }

    // Center of a node on screen
    private double nodeCX(SkillNode n) { return centerX() + offsetX + n.x() * scale; }
    private double nodeCY(SkillNode n) { return centerY() + offsetY + n.y() * scale; }

    // Top-left corner of a node on screen
    private int screenX(SkillNode n) { return (int) Math.round(nodeCX(n) - nodeSize() / 2.0); }
    private int screenY(SkillNode n) { return (int) Math.round(nodeCY(n) - nodeSize() / 2.0); }
    private boolean isAvailable(SkillNode n) {
        return unlocked().containsAll(n.parents());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor g, int mouseX, int mouseY, float partialTick) {
        super.extractRenderState(g, mouseX, mouseY, partialTick);

        // Frame and parchment-dark background
        g.fill(left() - 3, top() - 3, right() + 3, bottom() + 3, 0xFF6B5428);
        g.fill(left(), top(), right(), bottom(), 0xFF1C1610);

        g.enableScissor(left(), top(), right(), bottom()); // clip to the window

        // Lines first so nodes draw on top
        for (SkillNode node : SkillRegistry.NODES.values()) {
            for (String parentId : node.parents()) {
                SkillNode parent = SkillRegistry.NODES.get(parentId);
                if (parent == null) continue;
                int color = unlocked().contains(parentId) ? 0xFFE0B040 : 0xFF554433;
                drawLine(g, (int) nodeCX(parent), (int) nodeCY(parent),
                        (int) nodeCX(node),   (int) nodeCY(node), color);
            }
        }

        // Nodes
        SkillNode hovered = null;
        for (SkillNode node : SkillRegistry.NODES.values()) {
            int plate = unlocked().contains(node.id()) ? 0xFFE0B040
                    : isAvailable(node)            ? 0xFF8A7A5A
                    :                                0xFF3A3028;
            int s = nodeSize();
            int border = Math.max(1, (int) Math.round(2 * scale));
            int x = screenX(node), y = screenY(node);
            g.fill(x - border, y - border, x + s + border, y + s + border, 0xFF000000);
            g.fill(x, y, x + s, y + s, plate);

            // Icon: scale only this small piece, around the node's center
            g.pose().pushMatrix();
            g.pose().translate(x + s / 2f, y + s / 2f);
            g.pose().scale((float) scale, (float) scale);
            g.item(new ItemStack(node.icon()), -8, -8); // items are 16x16, so -8 centers them
            g.pose().popMatrix();

            // Price badge
            if (!unlocked().contains(node.id()) && isAvailable(node) && scale >= 0.6) {
                String price = String.valueOf(node.cost());
                int bw = font.width(price) + 3;
                int bh = font.lineHeight + 1;

                g.pose().pushMatrix();
                g.pose().translate(x + s + 2, y - 3);
                g.pose().scale(0.75f, 0.75f);
                g.fill(-bw, 0, 0, bh, 0xB0000000);
                g.text(font, price, -bw + 2, 1, canAfford(node) ? COST_OK : COST_NO);
                g.pose().popMatrix();
            }

            if (hit(node, mouseX, mouseY)) hovered = node;
        }

        g.disableScissor();

        if (hovered != null) drawTooltip(g, hovered, mouseX, mouseY);
    }

    // L-shaped connector: horizontal then vertical
    private void drawLine(GuiGraphicsExtractor g, int x1, int y1, int x2, int y2, int color) {
        g.fill(Math.min(x1, x2), y1 - 1, Math.max(x1, x2) + 1, y1 + 1, color);
        g.fill(x2 - 1, Math.min(y1, y2), x2 + 1, Math.max(y1, y2) + 1, color);
    }

    private boolean inWindow(double mx, double my) {
        return mx >= left() && mx < right() && my >= top() && my < bottom();
    }

    private boolean hit(SkillNode n, double mx, double my) {
        int x = screenX(n), y = screenY(n), s = nodeSize();
        return inWindow(mx, my) && mx >= x && mx < x + s && my >= y && my < y + s;
    }

    private boolean dragging = false;

    @Override
    public boolean mouseClicked(@NonNull MouseButtonEvent event, boolean doubleClick) {
        if (!inWindow(event.x(), event.y())) {
            return super.mouseClicked(event, doubleClick);
        }

        for (SkillNode node : SkillRegistry.NODES.values()) {
            if (hit(node, event.x(), event.y())) {
                if (SkillRules.isUnlockable(unlocked(), node)) {
                    ClientPacketDistributor.sendToServer(new UnlockSkillPayload(node.id()));
                    Minecraft.getInstance().getSoundManager().play(
                            SimpleSoundInstance.forUI(SoundEvents.EXPERIENCE_ORB_PICKUP, 1.0F));
                }
                return true;
            }
        }

        dragging = true; // pressed on empty space: start panning
        return true;
    }

    @Override
    public boolean mouseDragged(@NonNull MouseButtonEvent event, double dx, double dy) {
        if (!dragging) return false;
        offsetX += dx;
        offsetY += dy;
        return true;
    }

    @Override
    public boolean mouseReleased(@NonNull MouseButtonEvent event) {
        dragging = false;
        return true;
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        if (scrollY == 0 || !inWindow(mouseX, mouseY)) return false;

        double newScale = Math.clamp(scale * Math.pow(1.1, scrollY), 0.3, 3.0);
        double ratio = newScale / scale;

        // Keep the map point under the cursor in place
        offsetX = (mouseX - centerX()) - ((mouseX - centerX()) - offsetX) * ratio;
        offsetY = (mouseY - centerY()) - ((mouseY - centerY()) - offsetY) * ratio;

        scale = newScale;
        return true;
    }

    @Override
    public boolean keyPressed(@NonNull KeyEvent k) {
        if(OPEN_MENU.matches(k)) {
            this.onClose();
            return true;
        }
        return super.keyPressed(k);
    }

    private boolean canAfford(SkillNode n) {
        var p = Minecraft.getInstance().player;
        return p != null && (p.isCreative() || p.experienceLevel >= n.cost());
    }

    private record Line(String text, int color) {}

    private List<String> wrap(String text, int maxWidth) {
        List<String> out = new ArrayList<>();
        StringBuilder line = new StringBuilder();
        for (String word : text.split(" ")) {
            String test = line.isEmpty() ? word : line + " " + word;
            if (font.width(test) > maxWidth && !line.isEmpty()) {
                out.add(line.toString());
                line = new StringBuilder(word);
            } else {
                line = new StringBuilder(test);
            }
        }
        if (!line.isEmpty()) out.add(line.toString());
        return out;
    }

    private void drawTooltip(GuiGraphicsExtractor g, SkillNode n, int mouseX, int mouseY) {
        int maxTextWidth = 160;
        List<Line> lines = new ArrayList<>();

        lines.add(new Line(n.id(), 0xFFFFFFFF));
        for (String s : wrap(n.description(), maxTextWidth)) lines.add(new Line(s, 0xFFAAAAAA));
        if (!n.flavorText().equals("TODO")) {
            for (String s : wrap(n.flavorText(), maxTextWidth)) lines.add(new Line(s, 0xFF777777));
        }

        if (unlocked().contains(n.id())) {
            lines.add(new Line("Unlocked", 0xFFE0B040));
        } else if (!isAvailable(n)) {
            List<String> missing = n.parents().stream().filter(p -> !unlocked().contains(p)).toList();
            lines.add(new Line("Requires: " + String.join(", ", missing), COST_NO));
        } else {
            lines.add(new Line("Cost: " + n.cost() + " levels", canAfford(n) ? COST_OK : COST_NO));
        }

        int lineH = font.lineHeight + 2;
        int w = 0;
        for (Line l : lines) w = Math.max(w, font.width(l.text()));
        w += 10;
        int h = lines.size() * lineH + 6;

        int tx = Math.min(mouseX + 10, width - w - 2);
        int ty = Math.clamp(mouseY - 4, 2, height - h - 2);

        g.fill(tx - 1, ty - 1, tx + w + 1, ty + h + 1, 0xFFE0B040);
        g.fill(tx, ty, tx + w, ty + h, 0xF0100A04);

        int ly = ty + 4;
        for (Line l : lines) {
            g.text(font, l.text(), tx + 5, ly, l.color());
            ly += lineH;
        }
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}