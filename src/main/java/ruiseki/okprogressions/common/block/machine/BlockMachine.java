package ruiseki.okprogressions.common.block.machine;

import net.minecraft.block.material.Material;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

import com.cleanroommc.modularui.factory.GuiFactories;
import com.gtnewhorizon.gtnhlib.api.blockstate.BlockState;
import com.gtnewhorizon.gtnhlib.api.blockstate.BlockStates;
import com.gtnewhorizon.gtnhlib.api.blockstate.MetaProperty;
import com.gtnewhorizon.gtnhlib.api.blockstate.PropertyDefinition;

import ruiseki.okcore.block.BlockTile;
import ruiseki.okcore.block.IBlockDirection;
import ruiseki.okcore.datastructure.BlockPos;
import ruiseki.okcore.helper.DirectionHelpers;
import ruiseki.okcore.tileentity.TileEntityOK;

public abstract class BlockMachine extends BlockTile {

    public static final MetaProperty<ForgeDirection> DIRECTION = MetaProperty.ofEnum(
        "facing",
        0b111,
        ForgeDirection.NORTH,
        ForgeDirection.EAST,
        ForgeDirection.SOUTH,
        ForgeDirection.WEST,
        ForgeDirection.UP,
        ForgeDirection.DOWN);

    protected boolean isDirection;

    protected BlockMachine(Material material, Class<? extends TileEntityOK> tileEntity) {
        super(material, tileEntity);
        this.setHardness(3.0F);
        this.setResistance(5.0F);
        this.setStepSound(soundTypeMetal);
    }

    @Override
    public BlockState getStateForPlacement(World world, BlockPos pos, ForgeDirection facing, float hitX, float hitY,
        float hitZ, int meta, EntityLivingBase placer) {
        BlockState state = super.getStateForPlacement(world, pos, facing, hitX, hitY, hitZ, meta, placer);
        if (isDirection) state = state.with(DIRECTION, DirectionHelpers.yawToDirection6(placer));
        return state;
    }

    @Override
    public void defineProperties(PropertyDefinition.Builder properties) {
        super.defineProperties(properties);
        properties.add(DIRECTION);
    }

    @Override
    public void onBlockPlacedBy(World world, int x, int y, int z, EntityLivingBase placer, ItemStack stack) {
        super.onBlockPlacedBy(world, x, y, z, placer, stack);
        if (!isDirection) return;

        TileEntity tile = world.getTileEntity(x, y, z);
        if (tile instanceof IBlockDirection direction) {
            direction.setDirection(
                world,
                x,
                y,
                z,
                BlockStates.getState(world, x, y, z)
                    .get(DIRECTION));
        }
    }

    @Override
    public boolean onBlockActivated(World worldIn, int x, int y, int z, EntityPlayer player, int side, float subX,
        float subY, float subZ) {
        if (!worldIn.isRemote) {
            GuiFactories.tileEntity()
                .open(player, x, y, z);
        }
        return true;
    }

    @Override
    public boolean isKeepNBTOnDrop() {
        return false;
    }
}
