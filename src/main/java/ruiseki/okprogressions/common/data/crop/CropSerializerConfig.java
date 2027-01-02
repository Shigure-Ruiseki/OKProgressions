package ruiseki.okprogressions.common.data.crop;

import ruiseki.okcore.config.extendedconfig.RecipeConfig;
import ruiseki.okprogressions.OKProgressions;

public class CropSerializerConfig extends RecipeConfig<CropInfo> {

    /**
     * The unique instance.
     */
    public static CropSerializerConfig _instance;

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || this.getClass() != object.getClass()) return false;
        return this.getNamedId()
            .equals(((CropSerializerConfig) object).getNamedId());
    }

    @Override
    public int hashCode() {
        return 31 * this.getClass()
            .hashCode() + this.getNamedId()
                .hashCode();
    }

    public CropSerializerConfig() {
        super(OKProgressions._instance, true, "crop", null, config -> new CropSerializer());
    }
}
