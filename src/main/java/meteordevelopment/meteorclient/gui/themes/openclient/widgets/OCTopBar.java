/*
 * This file is part of the Meteor Client distribution (https://github.com/MeteorDevelopment/meteor-client).
 * Copyright (c) Meteor Development.
 */

package meteordevelopment.meteorclient.gui.themes.openclient.widgets;

import meteordevelopment.meteorclient.gui.renderer.GuiRenderer;
import meteordevelopment.meteorclient.gui.themes.openclient.OCWidget;
import meteordevelopment.meteorclient.gui.themes.openclient.OpenClientTheme;
import meteordevelopment.meteorclient.gui.tabs.Tab;
import meteordevelopment.meteorclient.gui.tabs.TabScreen;
import meteordevelopment.meteorclient.gui.tabs.Tabs;
import meteordevelopment.meteorclient.gui.widgets.WTopBar;
import meteordevelopment.meteorclient.gui.widgets.pressable.WPressable;
import meteordevelopment.meteorclient.utils.render.color.Color;
import net.minecraft.client.gui.screen.Screen;

import static meteordevelopment.meteorclient.MeteorClient.mc;
import static org.lwjgl.glfw.GLFW.glfwSetCursorPos;

/**
 * Top bar with Open Client tab buttons: active tab is accent-colored
 * with an underline bar, inactive tabs use secondary text.
 */
public class OCTopBar extends WTopBar implements OCWidget {
    @Override
    public void init() {
        for (Tab tab : Tabs.get()) {
            add(new OCTopBarButton(tab));
        }
    }

    @Override
    protected Color getButtonColor(boolean pressed, boolean hovered) {
        return theme().backgroundColor.get(pressed, hovered);
    }

    @Override
    protected Color getNameColor() {
        return theme().textColor.get();
    }

    protected class OCTopBarButton extends WPressable {
        private final Tab tab;

        public OCTopBarButton(Tab tab) {
            this.tab = tab;
        }

        @Override
        protected void onCalculateSize() {
            double pad = pad();

            width = pad + theme.textWidth(tab.name) + pad;
            height = pad + theme.textHeight() + pad;
        }

        @Override
        protected void onPressed(int button) {
            Screen screen = mc.currentScreen;

            if (!(screen instanceof TabScreen) || ((TabScreen) screen).tab != tab) {
                double mouseX = mc.mouse.getX();
                double mouseY = mc.mouse.getY();

                tab.openScreen(theme);
                glfwSetCursorPos(mc.getWindow().getHandle(), mouseX, mouseY);
            }
        }

        @Override
        protected void onRender(GuiRenderer renderer, double mouseX, double mouseY, double delta) {
            OpenClientTheme theme = theme();
            double pad = pad();
            boolean active = mc.currentScreen instanceof TabScreen && ((TabScreen) mc.currentScreen).tab == tab;

            if (active || mouseOver || pressed) {
                renderer.quad(x, y, width, height, theme.backgroundColor.get(pressed, mouseOver));
            }

            Color textC;
            if (active) textC = theme.accentColor.get();
            else if (mouseOver || pressed) textC = theme.textColor.get();
            else textC = theme.textSecondaryColor.get();

            renderer.text(tab.name, x + pad, y + pad, textC, false);

            if (active) {
                double s = theme.scale(2);
                renderer.quad(x + pad / 2, y + height - s, width - pad, s, theme.accentColor.get());
            }
        }
    }
}
