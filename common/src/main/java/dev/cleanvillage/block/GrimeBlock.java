package dev.cleanvillage.block;

import dev.cleanvillage.clean.Cleaning;
import dev.cleanvillage.item.ToolKind;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.MultifaceBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;

/**
 * Thin layer of grime that sticks to any face (like glow lichen).
 * LEVEL 3 = very dirty, 1 = almost clean. Each scrub lowers the level.
 */
public class GrimeBlock extends MultifaceBlock implements Cleanable {
    public static final IntegerProperty LEVEL = IntegerProperty.create("level", 1, 3);

    public static final com.mojang.serialization.MapCodec<GrimeBlock> CODEC = simpleCodec(GrimeBlock::new);
    private final net.minecraft.world.level.block.MultifaceSpreader spreader = new net.minecraft.world.level.block.MultifaceSpreader(this);

    public GrimeBlock(Properties props) {
        super(props);
        registerDefaultState(defaultBlockState().setValue(LEVEL, 3));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(LEVEL);
    }

    @Override
    protected com.mojang.serialization.MapCodec<GrimeBlock> codec() {
        return CODEC;
    }

    /** Dirt never spreads on its own; vanilla only asks for this when bone meal or worldgen spreads a face. */
    @Override
    public net.minecraft.world.level.block.MultifaceSpreader getSpreader() {
        return spreader;
    }

    @Override
    public boolean canClean(BlockState state, ToolKind tool) {
        return true;
    }

    @Override
    public int units(BlockState state) {
        return state.getValue(LEVEL);
    }

    @Override
    public BlockState cleanedOnce(BlockState state) {
        int lvl = state.getValue(LEVEL);
        if (lvl > 1) return state.setValue(LEVEL, lvl - 1);
        return Blocks.AIR.defaultBlockState();
    }


    @Override
    protected void onRemove(BlockState state, net.minecraft.world.level.Level level, BlockPos pos, BlockState newState, boolean movedByPiston) {
        super.onRemove(state, level, pos, newState, movedByPiston);
        if (!state.is(newState.getBlock()) && level instanceof ServerLevel serverLevel) {
            Cleaning.onDirtLost(serverLevel, pos, units(state));
        }
    }

    @Override
    protected float getDestroyProgress(BlockState state, net.minecraft.world.entity.player.Player player,
                                       net.minecraft.world.level.BlockGetter level, BlockPos pos) {
        return dev.cleanvillage.clean.Cleaning.destroyProgress(state, player);
    }
}
