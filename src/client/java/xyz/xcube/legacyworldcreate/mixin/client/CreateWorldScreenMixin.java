package xyz.xcube.legacyworldcreate.mixin.client;

import net.minecraft.client.gui.screens.worldselection.CreateWorldScreen;
import org.spongepowered.asm.mixin.Mixin;
import xyz.xcube.legacyworldcreate.client.world.CustomWorldSettings;
import xyz.xcube.legacyworldcreate.client.world.CustomWorldSettingsHolder;

@Mixin(CreateWorldScreen.class)
public class CreateWorldScreenMixin implements CustomWorldSettingsHolder {
    private CustomWorldSettings legacyworldcreate$customWorldSettings = new CustomWorldSettings();

    @Override
    public CustomWorldSettings legacyworldcreate$getCustomWorldSettings() {
        return this.legacyworldcreate$customWorldSettings;
    }

    @Override
    public void legacyworldcreate$setCustomWorldSettings(final CustomWorldSettings settings) {
        this.legacyworldcreate$customWorldSettings = settings;
    }
}
