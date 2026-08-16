package xyz.xcube.legacyworldcreate.mixin.client;

import java.util.List;
import net.minecraft.client.gui.screens.worldselection.WorldCreationUiState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xyz.xcube.legacyworldcreate.client.world.CustomWorldTypes;

@Mixin(WorldCreationUiState.class)
public abstract class WorldCreationUiStateMixin {
    @Shadow @Final private List<WorldCreationUiState.WorldTypeEntry> normalPresetList;
    @Shadow @Final private List<WorldCreationUiState.WorldTypeEntry> altPresetList;

    @Inject(method = "updatePresetLists", at = @At("TAIL"))
    private void legacyworldcreate$addCustomWorldType(final CallbackInfo ci) {
        this.legacyworldcreate$addIfMissing(this.normalPresetList);
        this.legacyworldcreate$addIfMissing(this.altPresetList);
    }

    @Inject(method = "setWorldType", at = @At("TAIL"))
    private void legacyworldcreate$notifyWorldTypeChange(final WorldCreationUiState.WorldTypeEntry worldType, final CallbackInfo ci) {
        ((WorldCreationUiState)(Object)this).onChanged();
    }

    private void legacyworldcreate$addIfMissing(final List<WorldCreationUiState.WorldTypeEntry> entries) {
        if (entries.stream().noneMatch(CustomWorldTypes::isCustom)) {
            entries.add(new WorldCreationUiState.WorldTypeEntry(null));
        }
    }
}
