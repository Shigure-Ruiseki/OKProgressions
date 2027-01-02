package ruiseki.okprogressions.common.data.crop;

import ruiseki.okcore.config.extendedconfig.RecipeTypeConfig;
import ruiseki.okcore.recipe.IRecipeType;
import ruiseki.okprogressions.OKProgressions;

public class CropTypeConfig extends RecipeTypeConfig<CropInfo> {

    /**
     * The unique instance.
     */
    public static CropTypeConfig _instance;

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || this.getClass() != object.getClass()) return false;
        return this.getNamedId()
            .equals(((CropTypeConfig) object).getNamedId());
    }

    @Override
    public int hashCode() {
        return 31 * this.getClass()
            .hashCode() + this.getNamedId()
                .hashCode();
    }

    public CropTypeConfig() {
        super(OKProgressions._instance, true, "crop", null, config -> new IRecipeType<CropInfo>() {});
    }
}
