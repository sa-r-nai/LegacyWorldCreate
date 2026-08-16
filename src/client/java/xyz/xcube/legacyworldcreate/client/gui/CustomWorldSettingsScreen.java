package xyz.xcube.legacyworldcreate.client.gui;

import java.util.Arrays;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.CycleButton;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.worldselection.CreateWorldScreen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import xyz.xcube.legacyworldcreate.client.world.CustomWorldFeature;
import xyz.xcube.legacyworldcreate.client.world.CustomWorldSettings;
import xyz.xcube.legacyworldcreate.client.world.CustomWorldSettings.FeatureSettings;
import xyz.xcube.legacyworldcreate.client.world.CustomWorldSettingsHolder;

public final class CustomWorldSettingsScreen extends Screen {
    private static final int PAGE_COUNT = 4;
    private final CreateWorldScreen parent;
    private final CustomWorldSettings settings;
    private int page = 1;
    private CustomWorldFeature selectedFeature = CustomWorldFeature.DIRT;

    public CustomWorldSettingsScreen(final CreateWorldScreen parent) {
        super(Component.translatable("legacyworldcreate.custom_world.title"));
        this.parent = parent;
        this.settings = ((CustomWorldSettingsHolder)parent).legacyworldcreate$getCustomWorldSettings().copy();
    }

    @Override
    protected void init() {
        this.addFooterControls();

        if (this.page == 2) {
            this.addFeatureControls();
        }
    }

    private void addFooterControls() {
        int margin = Math.max(8, Math.min(24, this.width / 20));
        int gap = 4;
        int controlsY = this.height - 28;
        int availableWidth = this.width - margin * 2;
        int doneWidth = Math.max(64, Math.min(80, availableWidth / 5));
        int resetWidth = this.page == 2 ? Math.max(58, Math.min(72, availableWidth / 5)) : 0;
        int gapCount = this.page == 2 ? 3 : 2;
        int navigationWidth = Math.max(30, (availableWidth - doneWidth - resetWidth - gap * gapCount) / 2);
        int x = margin;

        if (this.page == 2) {
            this.addRenderableWidget(
                Button.builder(Component.translatable("legacyworldcreate.custom_world.reset"), button -> {
                        this.settings.reset();
                        this.rebuildWidgets();
                    })
                    .bounds(x, controlsY, resetWidth, 20)
                    .build()
            );
            x += resetWidth + gap;
        }

        Button previous = this.addRenderableWidget(
            Button.builder(Component.translatable("legacyworldcreate.custom_world.previous"), button -> this.changePage(-1))
                .bounds(x, controlsY, navigationWidth, 20)
                .build()
        );
        previous.active = this.page > 1;
        x += navigationWidth + gap;

        Button next = this.addRenderableWidget(
            Button.builder(Component.translatable("legacyworldcreate.custom_world.next"), button -> this.changePage(1))
                .bounds(x, controlsY, navigationWidth, 20)
                .build()
        );
        next.active = this.page < PAGE_COUNT;
        x += navigationWidth + gap;

        this.addRenderableWidget(
            Button.builder(CommonComponents.GUI_DONE, button -> {
                    ((CustomWorldSettingsHolder)this.parent).legacyworldcreate$setCustomWorldSettings(this.settings.copy());
                    this.onClose();
                })
                .bounds(x, controlsY, doneWidth, 20)
                .build()
        );
    }

    private void addFeatureControls() {
        if (this.usesCompactLayout()) {
            this.addCompactFeatureControls();
            return;
        }

        CustomWorldFeature[] features = CustomWorldFeature.values();
        int margin = Math.max(16, Math.min(32, this.width / 20));
        int gap = Math.max(8, Math.min(18, this.width / 45));
        int availableWidth = this.width - margin * 2;
        int featurePanelWidth = Math.max(220, Math.min(330, availableWidth * 46 / 100));
        int left = margin;
        int top = 62;
        int buttonWidth = (featurePanelWidth - gap) / 2;

        for (int index = 0; index < features.length; index++) {
            CustomWorldFeature feature = features[index];
            int column = index % 2;
            int row = index / 2;
            Component label = feature == this.selectedFeature
                ? Component.literal("› ").append(feature.displayName()).append(Component.literal(" ‹"))
                : feature.displayName();
            this.addRenderableWidget(
                Button.builder(label, button -> {
                        this.selectedFeature = feature;
                        this.rebuildWidgets();
                    })
                    .bounds(left + column * (buttonWidth + 5), top + row * 22, buttonWidth, 20)
                    .build()
            );
        }

        int sliderLeft = left + featurePanelWidth + gap;
        int sliderWidth = this.width - margin - sliderLeft;
        int sliderTop = 112;
        this.addSliders(sliderLeft, sliderTop, sliderWidth, 30);
    }

    private void addCompactFeatureControls() {
        int margin = Math.max(8, Math.min(20, this.width / 16));
        int controlWidth = this.width - margin * 2;
        int top = 48;
        this.addRenderableWidget(
            CycleButton.<CustomWorldFeature>builder(CustomWorldFeature::displayName, this.selectedFeature)
                .withValues(Arrays.asList(CustomWorldFeature.values()))
                .create(
                    margin,
                    top,
                    controlWidth,
                    20,
                    Component.translatable("legacyworldcreate.custom_world.feature"),
                    (button, feature) -> {
                        this.selectedFeature = feature;
                        this.rebuildWidgets();
                    }
                )
        );
        this.addSliders(margin, top + 30, controlWidth, 24);
    }

    private void addSliders(final int left, final int top, final int width, final int spacing) {
        this.addRenderableWidget(
            new IntSlider(left, top, width, Component.translatable("legacyworldcreate.custom_world.size"), this.selected().size(), 1, 64, value -> this.updateSelected(value, null, null, null))
        );
        this.addRenderableWidget(
            new IntSlider(left, top + spacing, width, Component.translatable("legacyworldcreate.custom_world.tries"), this.selected().tries(), 1, 50, value -> this.updateSelected(null, value, null, null))
        );
        this.addRenderableWidget(
            new IntSlider(
                left,
                top + spacing * 2,
                width,
                Component.translatable("legacyworldcreate.custom_world.min_height"),
                this.selected().minHeight(),
                CustomWorldSettings.MIN_WORLD_HEIGHT,
                CustomWorldSettings.MAX_WORLD_HEIGHT,
                value -> this.updateSelected(null, null, value, null)
            )
        );
        this.addRenderableWidget(
            new IntSlider(
                left,
                top + spacing * 3,
                width,
                Component.translatable("legacyworldcreate.custom_world.max_height"),
                this.selected().maxHeight(),
                CustomWorldSettings.MIN_WORLD_HEIGHT,
                CustomWorldSettings.MAX_WORLD_HEIGHT,
                value -> this.updateSelected(null, null, null, value)
            )
        );
    }

    private boolean usesCompactLayout() {
        return this.width < 660 || this.height < 420;
    }

    private FeatureSettings selected() {
        return this.settings.get(this.selectedFeature);
    }

    private void updateSelected(final Integer size, final Integer tries, final Integer minHeight, final Integer maxHeight) {
        FeatureSettings current = this.selected();
        this.settings.set(
            this.selectedFeature,
            new FeatureSettings(
                size != null ? size : current.size(),
                tries != null ? tries : current.tries(),
                minHeight != null ? minHeight : current.minHeight(),
                maxHeight != null ? maxHeight : current.maxHeight()
            )
        );
    }

    private void changePage(final int direction) {
        this.page = Math.max(1, Math.min(PAGE_COUNT, this.page + direction));
        this.rebuildWidgets();
    }

    @Override
    public void onClose() {
        this.minecraft.gui.setScreen(this.parent);
    }

    @Override
    public void extractRenderState(final GuiGraphicsExtractor graphics, final int mouseX, final int mouseY, final float delta) {
        super.extractRenderState(graphics, mouseX, mouseY, delta);
        graphics.text(this.font, this.title, (this.width - this.font.width(this.title)) / 2, 18, 0xFFFFFF);
        Component pageLabel = Component.translatable("legacyworldcreate.custom_world.page", this.page, PAGE_COUNT);
        graphics.text(this.font, pageLabel, (this.width - this.font.width(pageLabel)) / 2, this.height - 45, 0xFFFFFF);

        if (this.page == 2 && !this.usesCompactLayout()) {
            Component selectedName = this.selectedFeature.displayName();
            int margin = Math.max(16, Math.min(32, this.width / 20));
            int gap = Math.max(8, Math.min(18, this.width / 45));
            int featurePanelWidth = Math.max(220, Math.min(330, (this.width - margin * 2) * 46 / 100));
            graphics.text(this.font, selectedName, margin + featurePanelWidth + gap, 75, 0xFFFFFF);
        }
    }
}
