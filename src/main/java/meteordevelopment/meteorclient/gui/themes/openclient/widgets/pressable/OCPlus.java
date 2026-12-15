/*
 * This file is part of the Meteor Client distribution (https://github.com/MeteorDevelopment/meteor-client).
 * Copyright (c) Meteor Development.
 */

package meteordevelopment.meteorclient.gui.themes.openclient.widgets.pressable;

import meteordevelopment.meteorclient.gui.renderer.GuiRenderer;
import meteordevelopment.meteorclient.gui.themes.openclient.OCWidget;
import meteordevelopment.meteorclient.gui.themes.openclient.OpenClientTheme;
import meteordevelopment.meteorclient.gui.widgets.pressable.WPlus;

public class OCPlus extends WPlus implements OCWidget {
    @Override
    protected void onRender(GuiRenderer renderer, double mouseX, double mouseY, double delta) {
        OpenClientTheme theme = theme();
        double pad = pad();
        double s = theme.scale(3);

        renderer.quad(x + pad, y + height / 2 - s / 2, width - pad * 2, s, theme.plusColor.get());
        renderer.quad(x + width / 2 - s / 2, y + pad, s, height - pad * 2, theme.plusColor.get());
    }
}
