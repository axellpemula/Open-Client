/*
 * This file is part of the Meteor Client distribution (https://github.com/MeteorDevelopment/meteor-client).
 * Copyright (c) Meteor Development.
 */

package meteordevelopment.meteorclient.gui.themes.openclient.widgets.pressable;

import meteordevelopment.meteorclient.gui.renderer.GuiRenderer;
import meteordevelopment.meteorclient.gui.themes.openclient.OCWidget;
import meteordevelopment.meteorclient.gui.themes.openclient.OpenClientTheme;
import meteordevelopment.meteorclient.gui.widgets.pressable.WCheckbox;
import net.minecraft.util.math.MathHelper;

/**
 * Checkbox that fills completely with the accent color when checked.
 */
public class OCCheckbox extends WCheckbox implements OCWidget {
    private double animProgress;

    public OCCheckbox(boolean checked) {
        super(checked);
        animProgress = checked ? 1 : 0;
    }

    @Override
    protected void onRender(GuiRenderer renderer, double mouseX, double mouseY, double delta) {
        OpenClientTheme theme = theme();

        animProgress += (checked ? 1 : -1) * delta * 14;
        animProgress = MathHelper.clamp(animProgress, 0, 1);

        renderBackground(renderer, this, pressed, mouseOver);

        if (animProgress > 0) {
            double s = theme.scale(2);
            double inset = s + (width - s * 2 - (width - s * 2) * animProgress) / 2;
            renderer.quad(x + inset, y + inset, width - inset * 2, height - inset * 2, theme.checkboxColor.get());
        }
    }
}
