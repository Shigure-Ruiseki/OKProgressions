package ruiseki.okprogressions.common.data.soil;

import ruiseki.okcore.config.extendedconfig.RecipeTypeConfig;
import ruiseki.okcore.recipe.IRecipeType;
import ruiseki.okprogressions.OKProgressions;

public class SoilTypeConfig extends RecipeTypeConfig<SoilInfo> {

    /**
     * The unique instance.
     */
    public static SoilTypeConfig _instance;

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || this.getClass() != object.getClass()) return false;
        return this.getNamedId()
            .equals(((SoilTypeConfig) object).getNamedId());
    }

    @Override
    public int hashCode() {
        return 31 * this.getClass()
            .hashCode() + this.getNamedId()
                .hashCode();
    }

    public SoilTypeConfig() {
        super(OKProgressions._instance, true, "soil", null, config -> new IRecipeType<SoilInfo>() {});
    }

}
