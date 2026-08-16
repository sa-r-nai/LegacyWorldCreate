package xyz.xcube.legacyworldcreate.client.world;

import net.minecraft.client.gui.screens.worldselection.WorldCreationUiState;

public final class CustomWorldTypes {
    private CustomWorldTypes() {
    }

    public static boolean isCustom(final WorldCreationUiState.WorldTypeEntry worldType) {
        return worldType.preset() == null;
    }
}
