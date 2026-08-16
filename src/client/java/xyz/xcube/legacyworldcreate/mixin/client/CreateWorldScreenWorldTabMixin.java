package xyz.xcube.legacyworldcreate.mixin.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.worldselection.CreateWorldScreen;
import net.minecraft.client.gui.screens.worldselection.WorldCreationUiState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xyz.xcube.legacyworldcreate.client.gui.CustomWorldSettingsScreen;
import xyz.xcube.legacyworldcreate.client.world.CustomWorldTypes;

@Mixin(targets = "net.minecraft.client.gui.screens.worldselection.CreateWorldScreen$WorldTab")
public abstract class CreateWorldScreenWorldTabMixin {
    @Shadow @Final private CreateWorldScreen this$0;
    @Shadow @Final private Button customizeTypeButton;

    @Inject(method = "<init>", at = @At("RETURN"))
    private void legacyworldcreate$enableCustomWorldEditor(final CreateWorldScreen parent, final CallbackInfo ci) {
        this.this$0.getUiState().addListener(this::legacyworldcreate$refreshCustomizeButton);
        this.legacyworldcreate$refreshCustomizeButton(this.this$0.getUiState());
    }

    @Inject(method = "openPresetEditor", at = @At("HEAD"), cancellable = true)
    private void legacyworldcreate$openCustomWorldEditor(final CallbackInfo ci) {
        if (CustomWorldTypes.isCustom(this.this$0.getUiState().getWorldType())) {
            Minecraft.getInstance().gui.setScreen(new CustomWorldSettingsScreen(this.this$0));
            ci.cancel();
        }
    }

    private void legacyworldcreate$refreshCustomizeButton(final WorldCreationUiState state) {
        this.customizeTypeButton.active = !state.isDebug() && (state.getPresetEditor() != null || CustomWorldTypes.isCustom(state.getWorldType()));
    }
}
