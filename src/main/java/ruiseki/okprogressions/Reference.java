package ruiseki.okprogressions;

public class Reference {

    public static final String MOD_ID = Tags.MOD_ID;
    public static final String MOD_NAME = Tags.MOD_NAME;
    public static final String MOD_VERSION = Tags.VERSION;
    public static final String MOD_DEPENDENCIES = "required-after:palettized;" + "required-after:gtnhlib@[0.12.32,);"
        + "required-after:modularui2@[2.3.94-1.7.10,);"
        + "required-after:okcore@[27.01.02.0,);"
        + "after:Baubles|Expanded;"
        + "after:Baubles;"
        + "after:NotEnoughItems;"
        + "after:Waila;";
    public static final String VERSION_URL = "https://raw.githubusercontent.com/Shigure-Ruiseki/OKProgressions/master/version/version.json";

    public static final String PROXY_COMMON = Tags.MOD_GROUP + ".proxy.CommonProxy";
    public static final String PROXY_CLIENT = Tags.MOD_GROUP + ".proxy.ClientProxy";
    public static final String GUI_FACTORY = Tags.MOD_GROUP + ".GuiConfigOverview$ExtendedConfigGuiFactory";

    public static final String PREFIX_MOD = MOD_ID + ":";
}
