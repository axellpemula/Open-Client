/*
 * This file is part of the Meteor Client distribution (https://github.com/MeteorDevelopment/meteor-client).
 * Copyright (c) Meteor Development.
 */

package meteordevelopment.meteorclient.gui.themes.openclient.widgets;

import meteordevelopment.meteorclient.gui.renderer.GuiRenderer;
import meteordevelopment.meteorclient.gui.themes.openclient.OCWidget;
import meteordevelopment.meteorclient.gui.themes.openclient.OpenClientTheme;
import meteordevelopment.meteorclient.gui.widgets.WVerticalSeparator;

/**
 * Vertical accent line that fades out towards the top and bottom.
 */
public class OCVerticalSeparator extends WVerticalSeparator implements OCWidget {
    @Override
    protected void onRender(GuiRenderer renderer, double mouseX, double mouseY, double delta) {
        OpenClientTheme theme = theme();
        double s = width;

        renderer.quad(x, y, s, height / 2, theme.separatorEdges.get(), theme.separatorEdges.get(), theme.separatorCenter.get(), theme.separatorCenter.get());
        renderer.quad(x, y + height / 2, s, height / 2, theme.separatorCenter.get(), theme.separatorCenter.get(), theme.separatorEdges.get(), theme.separatorEdges.get());
    }
}
