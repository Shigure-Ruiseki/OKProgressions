package ruiseki.okprogressions.common.data.soil;

import ruiseki.okcore.config.extendedconfig.RecipeConfig;
import ruiseki.okprogressions.OKProgressions;

public class SoilSerializerConfig extends RecipeConfig<SoilInfo> {

    /**
     * The unique instance.
     */
    public static SoilSerializerConfig _instance;

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || this.getClass() != object.getClass()) return false;
        return this.getNamedId()
            .equals(((SoilSerializerConfig) object).getNamedId());
    }

    @Override
    public int hashCode() {
        return 31 * this.getClass()
            .hashCode() + this.getNamedId()
                .hashCode();
    }

    public SoilSerializerConfig() {
        super(OKProgressions._instance, true, "soil", null, config -> new SoilSerializer());
    }
}
