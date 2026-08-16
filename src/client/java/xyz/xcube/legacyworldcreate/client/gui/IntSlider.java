package xyz.xcube.legacyworldcreate.client.gui;

import java.util.function.IntConsumer;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.network.chat.Component;

public final class IntSlider extends AbstractSliderButton {
    private final Component label;
    private final int min;
    private final int max;
    private final IntConsumer onChanged;

    public IntSlider(
        final int x, final int y, final int width, final Component label, final int initialValue, final int min, final int max, final IntConsumer onChanged
    ) {
        super(x, y, width, 20, Component.empty(), toSliderValue(initialValue, min, max));
        this.label = label;
        this.min = min;
        this.max = max;
        this.onChanged = onChanged;
        this.updateMessage();
    }

    @Override
    protected void updateMessage() {
        this.setMessage(Component.translatable("legacyworldcreate.custom_world.slider", this.label, this.currentValue()));
    }

    @Override
    protected void applyValue() {
        this.onChanged.accept(this.currentValue());
    }

    private int currentValue() {
        return this.min + (int)Math.round(this.value * (this.max - this.min));
    }

    private static double toSliderValue(final int value, final int min, final int max) {
        return (double)(Math.max(min, Math.min(max, value)) - min) / (max - min);
    }
}
