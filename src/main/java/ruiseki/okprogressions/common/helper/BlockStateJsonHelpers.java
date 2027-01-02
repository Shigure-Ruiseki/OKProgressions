package ruiseki.okprogressions.common.helper;

import net.minecraft.block.Block;

import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import com.gtnewhorizon.gtnhlib.api.blockstate.BlockState;
import com.gtnewhorizon.gtnhlib.api.blockstate.BlockStates;

import ruiseki.okcore.helper.GsonHelpers;

public final class BlockStateJsonHelpers {

    private BlockStateJsonHelpers() {}

    public static BlockState fromJson(JsonObject json, String key) {
        JsonObject stateJson = json.getAsJsonObject(key);
        String blockName = GsonHelpers.getAsString(stateJson, "block");
        Block block = (Block) Block.blockRegistry.getObject(blockName);
        if (block == null) {
            throw new JsonSyntaxException("Unknown block '" + blockName + "' in '" + key + "'");
        }
        return BlockStates.getState(block, GsonHelpers.getAsInt(stateJson, "meta", 0));
    }
}
