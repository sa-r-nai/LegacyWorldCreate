package xyz.xcube.legacyworldcreate.client.world;

import java.util.EnumMap;
import java.util.Map;

public final class CustomWorldSettings {
    public static final int MIN_WORLD_HEIGHT = -64;
    public static final int MAX_WORLD_HEIGHT = 320;
    private final EnumMap<CustomWorldFeature, FeatureSettings> features;

    public CustomWorldSettings() {
        this.features = new EnumMap<>(CustomWorldFeature.class);
        this.reset();
    }

    private CustomWorldSettings(final Map<CustomWorldFeature, FeatureSettings> features) {
        this.features = new EnumMap<>(features);
    }

    public FeatureSettings get(final CustomWorldFeature feature) {
        return this.features.get(feature);
    }

    public void set(final CustomWorldFeature feature, final FeatureSettings settings) {
        this.features.put(feature, settings.normalized());
    }

    public void reset() {
        for (CustomWorldFeature feature : CustomWorldFeature.values()) {
            this.features.put(feature, feature.defaults());
        }
    }

    public CustomWorldSettings copy() {
        return new CustomWorldSettings(this.features);
    }

    public record FeatureSettings(int size, int tries, int minHeight, int maxHeight) {
        public FeatureSettings normalized() {
            int normalizedSize = clamp(this.size, 1, 64);
            int normalizedTries = clamp(this.tries, 1, 50);
            int normalizedMin = clamp(this.minHeight, MIN_WORLD_HEIGHT, MAX_WORLD_HEIGHT);
            int normalizedMax = clamp(this.maxHeight, MIN_WORLD_HEIGHT, MAX_WORLD_HEIGHT);
            if (normalizedMin > normalizedMax) {
                normalizedMax = normalizedMin;
            }

            return new FeatureSettings(normalizedSize, normalizedTries, normalizedMin, normalizedMax);
        }

        private static int clamp(final int value, final int min, final int max) {
            return Math.max(min, Math.min(max, value));
        }
    }
}
